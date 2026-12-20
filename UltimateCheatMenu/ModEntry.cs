using System;
using Microsoft.Xna.Framework;
using Microsoft.Xna.Framework.Graphics;
using StardewModdingAPI;
using StardewModdingAPI.Events;
using StardewValley;
using StardewValley.Menus;
using StardewValley.BellsAndWhistles;

namespace UltimateCheatMenu;

internal sealed class ModEntry : Mod
{
    private bool infiniteEnergy;
    private bool immortal;
    private bool freezeTime;
    private int frozenTime;

    public override void Entry(IModHelper helper)
    {
        helper.Events.Input.ButtonPressed += OnButtonPressed;
        helper.Events.GameLoop.UpdateTicked += OnUpdateTicked;
        Monitor.Log("UltimateCheatMenu loaded. Press F8 in-game.", LogLevel.Info);
    }

    private void OnButtonPressed(object? sender, ButtonPressedEventArgs e)
    {
        if (!Context.IsWorldReady || e.Button != SButton.F8)
            return;

        if (Game1.activeClickableMenu is CheatMenu)
            Game1.exitActiveMenu();
        else if (Game1.activeClickableMenu is null)
            Game1.activeClickableMenu = new CheatMenu(this);

        Helper.Input.Suppress(e.Button);
    }

    private void OnUpdateTicked(object? sender, UpdateTickedEventArgs e)
    {
        if (!Context.IsWorldReady)
            return;

        try
        {
            if (immortal && Game1.player.health < Game1.player.maxHealth)
                Game1.player.health = Game1.player.maxHealth;

            if (infiniteEnergy && Game1.player.Stamina < Game1.player.MaxStamina)
                Game1.player.Stamina = Game1.player.MaxStamina;

            if (freezeTime && Game1.timeOfDay != frozenTime)
                Game1.timeOfDay = frozenTime;
        }
        catch (Exception ex)
        {
            Monitor.Log($"Cheat update failed: {ex}", LogLevel.Warn);
        }
    }

    internal void AddGold(int amount)
    {
        long value = (long)Game1.player.Money + amount;
        Game1.player.Money = (int)Math.Clamp(value, 0, int.MaxValue);
    }

    internal void ToggleImmortality() => immortal = !immortal;

    internal void ToggleEnergy()
    {
        infiniteEnergy = !infiniteEnergy;
        if (infiniteEnergy)
            Game1.player.Stamina = Game1.player.MaxStamina;
    }

    internal void ToggleTime()
    {
        freezeTime = !freezeTime;
        if (freezeTime)
            frozenTime = Game1.timeOfDay;
    }

    internal void Teleport(string location, int x, int y)
    {
        try
        {
            Game1.warpFarmer(location, x, y, false);
        }
        catch (Exception ex)
        {
            Monitor.Log($"Teleport to {location} failed: {ex.Message}", LogLevel.Warn);
        }
    }
}

internal sealed class CheatMenu : IClickableMenu
{
    private readonly ModEntry mod;
    private readonly (string Label, Action Action)[] actions;

    public CheatMenu(ModEntry mod)
        : base(Game1.uiViewport.Width / 2 - 230, Game1.uiViewport.Height / 2 - 280, 460, 560)
    {
        this.mod = mod;
        actions = new (string, Action)[]
        {
            ("+1,000 gold", () => mod.AddGold(1_000)),
            ("+10,000 gold", () => mod.AddGold(10_000)),
            ("+100,000 gold", () => mod.AddGold(100_000)),
            ("Toggle immortality", mod.ToggleImmortality),
            ("Toggle infinite energy", mod.ToggleEnergy),
            ("Freeze / unfreeze time", mod.ToggleTime),
            ("Warp: Farm", () => mod.Teleport("Farm", 64, 15)),
            ("Warp: Town", () => mod.Teleport("Town", 52, 50)),
            ("Warp: Beach", () => mod.Teleport("Beach", 30, 35)),
            ("Warp: Mines", () => mod.Teleport("UndergroundMine", 5, 5)),
            ("Warp: Desert", () => mod.Teleport("Desert", 30, 30)),
            ("Warp: Ginger Island", () => mod.Teleport("IslandSouth", 20, 20)),
            ("Close", Game1.exitActiveMenu)
        };
    }

    public override void receiveLeftClick(int x, int y, bool playSound = true)
    {
        base.receiveLeftClick(x, y, playSound);
        for (int i = 0; i < actions.Length; i++)
        {
            Rectangle bounds = GetButtonBounds(i);
            if (!bounds.Contains(x, y))
                continue;

            try { actions[i].Action(); }
            catch (Exception ex) { mod.Monitor.Log($"Menu action failed: {ex}", LogLevel.Warn); }
            if (i == actions.Length - 1)
                Game1.exitActiveMenu();
            return;
        }
    }

    private Rectangle GetButtonBounds(int index)
        => new(xPositionOnScreen + 30, yPositionOnScreen + 65 + index * 36, width - 60, 34);

    public override void draw(SpriteBatch b)
    {
        IClickableMenu.drawTextureBox(b, xPositionOnScreen, yPositionOnScreen, width, height, Color.White);
        SpriteText.drawString(b, "ULTIMATE CHEAT MENU", xPositionOnScreen + 42, yPositionOnScreen + 20);
        for (int i = 0; i < actions.Length; i++)
        {
            Rectangle r = GetButtonBounds(i);
            IClickableMenu.drawTextureBox(b, r.X, r.Y, r.Width, r.Height, Color.White);
            SpriteText.drawString(b, actions[i].Label, r.X + 12, r.Y + 5);
        }
        drawMouse(b);
    }
}
