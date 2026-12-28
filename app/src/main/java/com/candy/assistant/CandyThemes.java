package com.candy.assistant;

import android.graphics.Color;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: CandyTheme.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bS\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010`2\u0006\u0010a\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0011\u0010&\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0011\u0010(\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0011\u0010.\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0011\u00100\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0011\u00102\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0011\u00104\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0011\u00106\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0011\u00108\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0011\u0010:\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0011\u0010<\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0007R\u0011\u0010>\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0011\u0010@\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0011\u0010B\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R\u0011\u0010D\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0011\u0010F\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u0011\u0010H\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0007R\u0011\u0010J\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0007R\u0011\u0010L\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0007R\u0011\u0010N\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0007R\u0011\u0010P\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0007R\u0011\u0010R\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0007R\u0011\u0010T\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0007R\u0011\u0010V\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0007R\u000e\u0010X\u001a\u00020YX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020YX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00050\\¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^¨\u0006b"}, d2 = {"Lcom/candy/assistant/CandyThemes;", "", "<init>", "()V", "Aurora", "Lcom/candy/assistant/CandyTheme;", "getAurora", "()Lcom/candy/assistant/CandyTheme;", "Pearl", "getPearl", "Rose", "getRose", "Ocean", "getOcean", "CyberTech", "getCyberTech", "Sunset", "getSunset", "MidnightBlue", "getMidnightBlue", "Glass", "getGlass", "Matrix", "getMatrix", "PurpleFantasy", "getPurpleFantasy", "MinimalClean", "getMinimalClean", "DarkLuxury", "getDarkLuxury", "AnimeGaming", "getAnimeGaming", "NatureSoft", "getNatureSoft", "NeonFuture", "getNeonFuture", "Notebook", "getNotebook", "AuroraGradient", "getAuroraGradient", "DarkMinimal", "getDarkMinimal", "RoyalSapphire", "getRoyalSapphire", "EmeraldElite", "getEmeraldElite", "RoseGoldNoir", "getRoseGoldNoir", "PlatinumFrost", "getPlatinumFrost", "CrimsonVelvet", "getCrimsonVelvet", "CosmicNebula", "getCosmicNebula", "HolographicPearl", "getHolographicPearl", "ObsidianTitanium", "getObsidianTitanium", "ChampagneIvory", "getChampagneIvory", "OceanAbyss", "getOceanAbyss", "MidnightOrchid", "getMidnightOrchid", "SolarFlare", "getSolarFlare", "ClayNavy", "getClayNavy", "ClayDay", "getClayDay", "MidnightClay", "getMidnightClay", "ObsidianClay", "getObsidianClay", "Nocturne", "getNocturne", "Ember", "getEmber", "Abyss", "getAbyss", "Rosewood", "getRosewood", "Daylight", "getDaylight", "ClayPastel", "getClayPastel", "HoloViolet", "getHoloViolet", "CLAY_START", "", "PREMIUM_START", "all", "", "getAll", "()Ljava/util/List;", "outfitResName", "", "theme", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class CandyThemes {
    public static final int CLAY_START = 28;
    public static final int PREMIUM_START = 16;
    public static final CandyThemes INSTANCE = new CandyThemes();
    private static final CandyTheme Aurora = new CandyTheme("Neon Dark (Default Style)", Color.rgb(2, 6, 28), Color.rgb(6, 7, 40), Color.rgb(10, 18, 54), Color.rgb(20, 30, 84), -1, Color.rgb(150, 160, 225), Color.rgb(34, 229, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(155, 92, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(61, 123, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 79, 216), 0.0f, "Navy • Cyan • Purple • Pink");
    private static final CandyTheme Pearl = new CandyTheme("Light Mode", Color.rgb(246, 248, 254), Color.rgb(228, 232, 250), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(240, 243, 252), Color.rgb(24, 26, 44), Color.rgb(100, 106, 134), Color.rgb(56, 108, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(150, 76, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(93, 137, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 90, 180), 1.0f, "Clean light glass");
    private static final CandyTheme Rose = new CandyTheme("Rose Pulse", Color.rgb(24, 6, 22), Color.rgb(52, 10, 44), Color.rgb(50, 22, 46), Color.rgb(70, 30, 60), -1, Color.rgb(212, 172, 196), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 118, 196), Color.rgb(190, 96, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 82, 144), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 160, 120), 0.0f, "Pink • Magenta • Peach");
    private static final CandyTheme Ocean = new CandyTheme("Ocean Aurora", Color.rgb(3, 14, 26), Color.rgb(4, 40, 56), Color.rgb(16, 40, 54), Color.rgb(22, 56, 72), -1, Color.rgb(158, 196, 208), Color.rgb(62, 238, 216), Color.rgb(60, 152, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(34, 181, 185), Color.rgb(150, 124, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Teal • Blue • Indigo");
    private static final CandyTheme CyberTech = new CandyTheme("Cyber Tech", Color.rgb(0, 8, 20), Color.rgb(0, 30, 52), Color.rgb(4, 22, 40), Color.rgb(6, 38, 62), -1, Color.rgb(130, 205, 225), Color.rgb(0, 238, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(0, 112, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(0, 180, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(40, KotlinVersion.MAX_COMPONENT_VALUE, 220), 0.0f, "Electric cyan • Tech");
    private static final CandyTheme Sunset = new CandyTheme("Sunset Vibes", Color.rgb(70, 22, 50), Color.rgb(132, 49, 42), Color.rgb(86, 38, 58), Color.rgb(118, 54, 68), -1, Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 210, 194), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 151, 93), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 92, 163), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 170, 108), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 214, 127), 0.0f, "Sunset • Coral • Rose");
    private static final CandyTheme MidnightBlue = new CandyTheme("Midnight Blue", Color.rgb(1, 10, 35), Color.rgb(0, 20, 65), Color.rgb(5, 23, 58), Color.rgb(10, 36, 82), -1, Color.rgb(151, 184, 235), Color.rgb(32, 125, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(74, 80, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(35, 100, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(0, 218, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Deep blue • Ice");
    private static final CandyTheme Glass = new CandyTheme("Glassmorphism", Color.rgb(64, 92, 140), Color.rgb(136, 91, 165), Color.rgb(73, 94, 142), Color.rgb(116, 119, 178), -1, Color.rgb(230, 232, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(99, 220, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(181, 124, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(125, 183, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 140, 225), 0.25f, "Frosted glass • Aurora");
    private static final CandyTheme Matrix = new CandyTheme("Matrix Green", Color.rgb(0, 12, 8), Color.rgb(0, 34, 18), Color.rgb(0, 25, 15), Color.rgb(0, 48, 27), Color.rgb(225, KotlinVersion.MAX_COMPONENT_VALUE, 232), Color.rgb(122, 196, 144), Color.rgb(0, KotlinVersion.MAX_COMPONENT_VALUE, 105), Color.rgb(45, 190, 86), Color.rgb(0, 180, 80), Color.rgb(155, KotlinVersion.MAX_COMPONENT_VALUE, 60), 0.0f, "Emerald • Digital");
    private static final CandyTheme PurpleFantasy = new CandyTheme("Purple Fantasy", Color.rgb(20, 6, 48), Color.rgb(58, 15, 92), Color.rgb(39, 17, 70), Color.rgb(62, 28, 100), -1, Color.rgb(204, 176, 242), Color.rgb(179, 99, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(91, 135, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(160, 95, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 91, 225), 0.0f, "Violet • Dream");
    private static final CandyTheme MinimalClean = new CandyTheme("Minimal Clean", Color.rgb(246, 249, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(229, 238, 252), -1, Color.rgb(240, 245, 253), Color.rgb(24, 35, 60), Color.rgb(100, 117, 148), Color.rgb(37, 125, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(102, 91, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(70, 143, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(35, 190, 225), 1.0f, "Clean • Bright • Simple");
    private static final CandyTheme DarkLuxury = new CandyTheme("Dark Luxury", Color.rgb(8, 8, 10), Color.rgb(26, 21, 14), Color.rgb(24, 22, 20), Color.rgb(40, 34, 25), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 246, 220), Color.rgb(184, 170, 140), Color.rgb(245, 196, 85), Color.rgb(189, 137, 45), Color.rgb(210, 165, 68), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 224, 145), 0.0f, "Obsidian • Gold");
    private static final CandyTheme AnimeGaming = new CandyTheme("Anime / Gaming", Color.rgb(10, 5, 32), Color.rgb(20, 13, 66), Color.rgb(24, 15, 55), Color.rgb(37, 23, 83), -1, Color.rgb(183, 171, 238), Color.rgb(0, 231, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 40, 220), Color.rgb(87, 93, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 68, 146), 0.0f, "Arcade • Neon");
    private static final CandyTheme NatureSoft = new CandyTheme("Nature / Soft", Color.rgb(239, 247, 226), Color.rgb(215, 235, 207), Color.rgb(250, 253, 243), Color.rgb(232, 245, 224), Color.rgb(38, 68, 48), Color.rgb(100, 132, 105), Color.rgb(67, 145, 92), Color.rgb(143, 176, 98), Color.rgb(106, 165, 110), Color.rgb(202, 157, 96), 1.0f, "Sage • Leaf • Calm");
    private static final CandyTheme NeonFuture = new CandyTheme("Neon Dark Futuristic", Color.rgb(0, 3, 20), Color.rgb(9, 8, 38), Color.rgb(7, 12, 40), Color.rgb(19, 20, 66), -1, Color.rgb(151, 169, 229), Color.rgb(0, 238, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 34, 214), Color.rgb(52, 94, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 55, 139), 0.0f, "Laser • Neon • Future");
    private static final CandyTheme Notebook = new CandyTheme("Notebook / Sketch", Color.rgb(249, 239, 215), Color.rgb(232, 211, 177), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 248, 229), Color.rgb(244, 228, 199), Color.rgb(75, 50, 31), Color.rgb(130, 98, 68), Color.rgb(151, 93, 53), Color.rgb(187, WebSocketProtocol.PAYLOAD_SHORT, 74), Color.rgb(180, 120, 69), Color.rgb(90, 125, 84), 1.0f, "Paper • Ink • Warm");
    private static final CandyTheme AuroraGradient = new CandyTheme("Aurora / Gradient", Color.rgb(44, 66, 124), Color.rgb(119, 72, 153), Color.rgb(73, 89, 153), Color.rgb(120, 98, 180), -1, Color.rgb(224, 221, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(94, 224, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(207, 115, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(132, 157, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 132, 220), 0.18f, "Aurora • Gradient");
    private static final CandyTheme DarkMinimal = new CandyTheme("Dark Minimal", Color.rgb(10, 12, 17), Color.rgb(19, 23, 31), Color.rgb(22, 26, 35), Color.rgb(31, 36, 47), Color.rgb(244, 247, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(151, 160, 178), Color.rgb(113, 188, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(151, 164, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(92, 150, 220), Color.rgb(189, 202, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Charcoal • Professional");
    private static final CandyTheme RoyalSapphire = new CandyTheme("Royal Sapphire", Color.rgb(2, 8, 34), Color.rgb(8, 22, 78), Color.rgb(10, 26, 70), Color.rgb(18, 42, 108), -1, Color.rgb(160, 184, 238), Color.rgb(92, 150, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(60, 100, 235), Color.rgb(120, 170, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(214, 226, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Sapphire • Silver • Royal");
    private static final CandyTheme EmeraldElite = new CandyTheme("Emerald Elite", Color.rgb(2, 18, 14), Color.rgb(5, 44, 32), Color.rgb(8, 34, 26), Color.rgb(14, 58, 42), Color.rgb(228, KotlinVersion.MAX_COMPONENT_VALUE, 240), Color.rgb(132, 200, 168), Color.rgb(52, 232, 160), Color.rgb(212, 184, 92), Color.rgb(40, 190, 130), Color.rgb(244, 214, 128), 0.0f, "Emerald • Champagne Gold");
    private static final CandyTheme RoseGoldNoir = new CandyTheme("Rose Gold Noir", Color.rgb(14, 8, 12), Color.rgb(40, 22, 28), Color.rgb(32, 20, 24), Color.rgb(52, 32, 38), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 238, 232), Color.rgb(198, 160, 152), Color.rgb(240, 168, 150), Color.rgb(214, 120, 130), Color.rgb(226, 146, 138), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 205, 180), 0.0f, "Noir • Rose Gold");
    private static final CandyTheme PlatinumFrost = new CandyTheme("Platinum Frost", Color.rgb(244, 247, 251), Color.rgb(220, 228, 240), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(236, 241, 249), Color.rgb(28, 36, 52), Color.rgb(104, 116, 140), Color.rgb(70, 96, 150), Color.rgb(110, 130, 185), Color.rgb(98, 122, 176), Color.rgb(150, 170, 210), 1.0f, "Platinum • Ice • Steel");
    private static final CandyTheme CrimsonVelvet = new CandyTheme("Crimson Velvet", Color.rgb(22, 2, 8), Color.rgb(62, 6, 22), Color.rgb(44, 10, 22), Color.rgb(70, 16, 34), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 232, 236), Color.rgb(214, 156, 168), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 64, 100), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 150, 86), Color.rgb(230, 50, 90), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 190, 120), 0.0f, "Velvet red • Ember");
    private static final CandyTheme CosmicNebula = new CandyTheme("Cosmic Nebula", Color.rgb(6, 2, 24), Color.rgb(34, 8, 70), Color.rgb(24, 12, 56), Color.rgb(42, 20, 90), -1, Color.rgb(196, 172, 240), Color.rgb(190, 110, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(70, 150, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(150, 100, 250), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 110, 200), 0.0f, "Nebula • Violet • Pink");
    private static final CandyTheme HolographicPearl = new CandyTheme("Holographic Pearl", Color.rgb(250, 246, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(226, 238, 252), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(244, 240, 252), Color.rgb(36, 30, 60), Color.rgb(118, 108, 150), Color.rgb(140, 92, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(40, 180, 230), Color.rgb(110, 130, 250), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 120, 190), 1.0f, "Pearl • Iridescent");
    private static final CandyTheme ObsidianTitanium = new CandyTheme("Obsidian Titanium", Color.rgb(8, 9, 12), Color.rgb(24, 28, 34), Color.rgb(20, 23, 28), Color.rgb(32, 37, 45), Color.rgb(238, 242, 248), Color.rgb(150, 158, 170), Color.rgb(170, 190, 214), Color.rgb(120, 140, 170), Color.rgb(140, 160, 190), Color.rgb(214, 226, 244), 0.0f, "Titanium • Graphite");
    private static final CandyTheme ChampagneIvory = new CandyTheme("Champagne Ivory", Color.rgb(252, 246, 234), Color.rgb(238, 224, 198), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 252, 244), Color.rgb(246, 237, 216), Color.rgb(62, 46, 24), Color.rgb(132, 110, 76), Color.rgb(176, 128, 40), Color.rgb(206, 160, 70), Color.rgb(190, 142, 52), Color.rgb(224, 188, 110), 1.0f, "Ivory • Champagne Gold");
    private static final CandyTheme OceanAbyss = new CandyTheme("Ocean Abyss", Color.rgb(0, 6, 18), Color.rgb(0, 26, 52), Color.rgb(4, 20, 42), Color.rgb(8, 34, 66), -1, Color.rgb(130, 190, 220), Color.rgb(0, 200, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(0, 120, 200), Color.rgb(20, 160, 220), Color.rgb(110, 240, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Abyss • Deep Cyan");
    private static final CandyTheme MidnightOrchid = new CandyTheme("Midnight Orchid", Color.rgb(16, 4, 28), Color.rgb(46, 10, 62), Color.rgb(34, 14, 48), Color.rgb(54, 22, 74), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 236, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(206, 164, 220), Color.rgb(232, 110, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(160, 90, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(200, 96, 240), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 150, 210), 0.0f, "Orchid • Plum");
    private static final CandyTheme SolarFlare = new CandyTheme("Solar Flare", Color.rgb(22, 6, 2), Color.rgb(66, 22, 4), Color.rgb(46, 18, 8), Color.rgb(70, 30, 12), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 240, 222), Color.rgb(220, 176, 140), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 170, 40), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 96, 40), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 140, 40), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 210, 90), 0.0f, "Amber • Flame");
    private static final CandyTheme ClayNavy = new CandyTheme("Clay Navy", Color.rgb(20, 27, 64), Color.rgb(28, 40, 92), Color.rgb(38, 52, 108), Color.rgb(50, 68, 134), -1, Color.rgb(150, 166, 218), Color.rgb(52, 160, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(92, 120, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(80, 140, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(160, 120, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Gehra navy + neon neela, mota clay tiles");
    private static final CandyTheme ClayDay = new CandyTheme("Clay Day", Color.rgb(232, 240, 252), Color.rgb(214, 228, 248), Color.rgb(250, 252, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(232, 240, 252), Color.rgb(24, 34, 66), Color.rgb(96, 112, 146), Color.rgb(47, 140, 245), Color.rgb(88, 120, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(120, 170, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(140, 110, KotlinVersion.MAX_COMPONENT_VALUE), 1.0f, "Halka neela-safed, clay tiles");
    private static final CandyTheme MidnightClay = new CandyTheme("Midnight", Color.rgb(10, 14, 26), Color.rgb(14, 20, 38), Color.rgb(24, 30, 52), Color.rgb(32, 40, 68), -1, Color.rgb(140, 152, 190), Color.rgb(74, 120, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(100, 90, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(90, 130, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(150, 110, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Shaant, lagbhag kaala neela");
    private static final CandyTheme ObsidianClay = new CandyTheme("Obsidian", Color.rgb(10, 10, 12), Color.rgb(20, 20, 24), Color.rgb(28, 28, 34), Color.rgb(38, 38, 46), Color.rgb(240, 240, 245), Color.rgb(150, 150, 165), Color.rgb(120, 124, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(150, 110, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(140, 140, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(180, 130, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Neutral grey, ek thanda accent");
    private static final CandyTheme Nocturne = new CandyTheme("Nocturne", Color.rgb(12, 8, 26), Color.rgb(24, 14, 50), Color.rgb(34, 22, 64), Color.rgb(46, 30, 84), -1, Color.rgb(176, 160, 220), Color.rgb(140, 90, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(110, 80, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(160, 120, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(220, 110, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Gehra indigo + violet");
    private static final CandyTheme Ember = new CandyTheme("Ember", Color.rgb(16, 12, 10), Color.rgb(30, 22, 18), Color.rgb(40, 31, 26), Color.rgb(54, 42, 34), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 240, 225), Color.rgb(200, 170, 140), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 160, 60), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 120, 50), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 180, 90), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 90, 70), 0.0f, "Garam carbon + amber");
    private static final CandyTheme Abyss = new CandyTheme("Abyss", Color.rgb(4, 16, 18), Color.rgb(6, 32, 34), Color.rgb(12, 40, 42), Color.rgb(16, 56, 58), Color.rgb(225, KotlinVersion.MAX_COMPONENT_VALUE, 250), Color.rgb(130, 195, 190), Color.rgb(40, 225, 200), Color.rgb(0, 190, 220), Color.rgb(60, 210, 200), Color.rgb(90, 160, KotlinVersion.MAX_COMPONENT_VALUE), 0.0f, "Gehra teal + cyan");
    private static final CandyTheme Rosewood = new CandyTheme("Rosewood", Color.rgb(24, 10, 18), Color.rgb(44, 18, 32), Color.rgb(54, 26, 42), Color.rgb(74, 36, 58), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 236, 240), Color.rgb(210, 160, 178), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 112, 140), Color.rgb(230, 90, 150), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 140, 160), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 170, 120), 0.0f, "Garam plum + rose");
    private static final CandyTheme Daylight = new CandyTheme("Daylight", Color.rgb(246, 248, 254), Color.rgb(232, 238, 250), -1, Color.rgb(240, 243, 252), Color.rgb(24, 28, 48), Color.rgb(100, 108, 136), Color.rgb(40, 100, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(110, 80, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(90, 130, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 90, 170), 1.0f, "Light background (kahin kahin kami dikh sakti hai)");
    private static final CandyTheme ClayPastel = new CandyTheme("Clay Pastel", Color.rgb(238, 241, 251), Color.rgb(220, 227, 246), -1, Color.rgb(233, 237, 250), Color.rgb(43, 51, 80), Color.rgb(93, 102, 136), Color.rgb(79, 134, 240), Color.rgb(91, 124, 250), Color.rgb(88, 201, 240), Color.rgb(240, 150, 190), 1.0f, "Mulayam pastel, mitti jaisa 3D");
    private static final CandyTheme HoloViolet = new CandyTheme("Holo Violet", Color.rgb(22, 12, 66), Color.rgb(52, 30, 128), Color.rgb(44, 30, 112), Color.rgb(68, 46, 150), -1, Color.rgb(206, 192, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(96, 196, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(160, 104, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(122, 140, KotlinVersion.MAX_COMPONENT_VALUE), Color.rgb(KotlinVersion.MAX_COMPONENT_VALUE, 96, 205), 0.0f, "Cyan • Violet • Neon pink glass");
    private static final List<CandyTheme> all = CollectionsKt.listOf((Object[]) new CandyTheme[]{Aurora, Pearl, CyberTech, Sunset, MidnightBlue, Glass, Matrix, PurpleFantasy, MinimalClean, DarkLuxury, AnimeGaming, NatureSoft, NeonFuture, Notebook, AuroraGradient, DarkMinimal, RoyalSapphire, EmeraldElite, RoseGoldNoir, PlatinumFrost, CrimsonVelvet, CosmicNebula, HolographicPearl, ObsidianTitanium, ChampagneIvory, OceanAbyss, MidnightOrchid, SolarFlare, ClayNavy, ClayDay, MidnightClay, ObsidianClay, Nocturne, Ember, Abyss, Rosewood, Daylight, ClayPastel, HoloViolet});

    private CandyThemes() {
    }

    public final CandyTheme getAurora() {
        return Aurora;
    }

    public final CandyTheme getPearl() {
        return Pearl;
    }

    public final CandyTheme getRose() {
        return Rose;
    }

    public final CandyTheme getOcean() {
        return Ocean;
    }

    public final CandyTheme getCyberTech() {
        return CyberTech;
    }

    public final CandyTheme getSunset() {
        return Sunset;
    }

    public final CandyTheme getMidnightBlue() {
        return MidnightBlue;
    }

    public final CandyTheme getGlass() {
        return Glass;
    }

    public final CandyTheme getMatrix() {
        return Matrix;
    }

    public final CandyTheme getPurpleFantasy() {
        return PurpleFantasy;
    }

    public final CandyTheme getMinimalClean() {
        return MinimalClean;
    }

    public final CandyTheme getDarkLuxury() {
        return DarkLuxury;
    }

    public final CandyTheme getAnimeGaming() {
        return AnimeGaming;
    }

    public final CandyTheme getNatureSoft() {
        return NatureSoft;
    }

    public final CandyTheme getNeonFuture() {
        return NeonFuture;
    }

    public final CandyTheme getNotebook() {
        return Notebook;
    }

    public final CandyTheme getAuroraGradient() {
        return AuroraGradient;
    }

    public final CandyTheme getDarkMinimal() {
        return DarkMinimal;
    }

    public final CandyTheme getRoyalSapphire() {
        return RoyalSapphire;
    }

    public final CandyTheme getEmeraldElite() {
        return EmeraldElite;
    }

    public final CandyTheme getRoseGoldNoir() {
        return RoseGoldNoir;
    }

    public final CandyTheme getPlatinumFrost() {
        return PlatinumFrost;
    }

    public final CandyTheme getCrimsonVelvet() {
        return CrimsonVelvet;
    }

    public final CandyTheme getCosmicNebula() {
        return CosmicNebula;
    }

    public final CandyTheme getHolographicPearl() {
        return HolographicPearl;
    }

    public final CandyTheme getObsidianTitanium() {
        return ObsidianTitanium;
    }

    public final CandyTheme getChampagneIvory() {
        return ChampagneIvory;
    }

    public final CandyTheme getOceanAbyss() {
        return OceanAbyss;
    }

    public final CandyTheme getMidnightOrchid() {
        return MidnightOrchid;
    }

    public final CandyTheme getSolarFlare() {
        return SolarFlare;
    }

    public final CandyTheme getClayNavy() {
        return ClayNavy;
    }

    public final CandyTheme getClayDay() {
        return ClayDay;
    }

    public final CandyTheme getMidnightClay() {
        return MidnightClay;
    }

    public final CandyTheme getObsidianClay() {
        return ObsidianClay;
    }

    public final CandyTheme getNocturne() {
        return Nocturne;
    }

    public final CandyTheme getEmber() {
        return Ember;
    }

    public final CandyTheme getAbyss() {
        return Abyss;
    }

    public final CandyTheme getRosewood() {
        return Rosewood;
    }

    public final CandyTheme getDaylight() {
        return Daylight;
    }

    public final CandyTheme getClayPastel() {
        return ClayPastel;
    }

    public final CandyTheme getHoloViolet() {
        return HoloViolet;
    }

    public final List<CandyTheme> getAll() {
        return all;
    }

    public final String outfitResName(CandyTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        int index$iv = 0;
        Iterator<CandyTheme> it = all.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                CandyTheme it2 = (CandyTheme) item$iv;
                if (Intrinsics.areEqual(it2.getName(), theme.getName())) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int i = index$iv;
        if (i < 0) {
            return null;
        }
        String str = String.format("avatar_outfit_%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
