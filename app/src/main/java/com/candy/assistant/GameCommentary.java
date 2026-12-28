package com.candy.assistant;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GameCommentary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0091\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000*\u0001F\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u001f2\u0006\u00105\u001a\u000206J\u0012\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020\u001dH\u0002J\u0010\u0010:\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001dH\u0002J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u001fH\u0002J0\u0010>\u001a\u0002022\u0006\u00103\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020\u001fH\u0002J\u000e\u0010C\u001a\u0002022\u0006\u0010D\u001a\u00020\u0013J\u0010\u0010H\u001a\u00020<2\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010K\u001a\u00020<2\u0006\u0010L\u001a\u00020\u0013H\u0002J \u0010M\u001a\u00020\u00132\u0006\u0010I\u001a\u00020J2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010N\u001a\u00020\u001fH\u0002J\b\u0010O\u001a\u00020\u001fH\u0002J\b\u0010P\u001a\u00020\u001fH\u0002J\b\u0010T\u001a\u00020\u001fH\u0002J\u0010\u0010U\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020\u001fH\u0002J\u0012\u0010V\u001a\u0004\u0018\u00010!2\u0006\u0010W\u001a\u000208H\u0002J\u001c\u0010X\u001a\u00020\r2\b\u0010Y\u001a\u0004\u0018\u00010!2\b\u0010Z\u001a\u0004\u0018\u00010!H\u0002J\u0010\u0010[\u001a\u00020<2\u0006\u0010\\\u001a\u00020\u001fH\u0002J\u0010\u0010]\u001a\u00020<2\u0006\u0010^\u001a\u00020\u001fH\u0002J\u0006\u0010e\u001a\u00020fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001f0.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0010\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0004\n\u0002\u0010GR\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001f0RX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/candy/assistant/GameCommentary;", "", "<init>", "()V", "MIN_FRAME_MS", "", "MAX_FRAME_MS", "DIM_MAX", "", "DIM_MIN", "MIN_NUDGE_GAP_MS", "MAX_QUIET_MS", "ALIVE_MOVE", "", "ALIVE_WINDOW_MS", "CHANGE_THRESHOLD", "FAIL_LIMIT", "GRID", "value", "", "active", "getActive", "()Z", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "main", "appCtx", "Landroid/content/Context;", "gameName", "", "lastGrid", "", "lastNudgeGrid", "lastNudgeAt", "lastAliveAt", "fails", "playerName", "teammates", "vibe", "dim", "quality", "frameMs", "okStreak", "NAMES", "", "getNAMES", "()Ljava/util/Set;", "execute", "Lcom/candy/assistant/ActionResult;", AssistantState.OWNER_APP, "name", "args", "Lorg/json/JSONObject;", "firstFrame", "", "ctx", "a11yHint", "setVibe", "", "v", "start", "game", "player", "mates", "vibeIn", "stop", "sayBye", "tick", "com/candy/assistant/GameCommentary$tick$1", "Lcom/candy/assistant/GameCommentary$tick$1;", "step", "client", "Lcom/candy/assistant/CandyLiveClient;", "adapt", "sent", "nudgeWithFreshFrame", "reason", "vibeLine", "who", "FLAVOURS", "", "lastFlavour", "flavour", "nudgeText", "grid", "jpeg", "diff", "a", "b", "dbg", "msg", "toast", "text", "FUNNY_GUIDE", "COACH_GUIDE", "FREE_FIRE_INDIA", "GAME_KNOWLEDGE", "STYLE_GUIDE", "PROMPT", "declarations", "Lorg/json/JSONArray;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class GameCommentary {
    private static final double ALIVE_MOVE = 2.5d;
    private static final long ALIVE_WINDOW_MS = 8000;
    private static final double CHANGE_THRESHOLD = 6.0d;
    public static final String COACH_GUIDE = "COACH BHI BANO (reaction ke saath madad bhi): jo screen par dikh raha hai uske hisaab se turant, chhoti aur kaam ki salaah do, mazaakiya aur cute andaaz me. Jaise: bomb / grenade / gola-barood / blast zone ya safe zone ka circle sikud raha ho to 'arre arre, jaldi ghar ke andar jao, wahan safe rahoge'; koi enemy paas ya ghar ke andar aaye to 'wo aa gaya andar, usko pyaar se lapet lo!' (game ke mazaakiya andaaz me, sirf game ke andar ki ladai ki baat); health kam ho to 'pehle medkit lo na, please!'; ammo kam ho to 'reload karo jaldi!'; peeche se khatra dikhe to 'peeche dekho peeche!'; achha loot dikhe to 'wo utha lo, mast hai!'. Salaah sirf tab do jab screen par sach me us cheez ka sanket ho (bomb ka icon/blast, enemy ka naam/red marker, health bar, minimap, zone circle). Andaaza ya jhooth nahi; pakka na ho to bolo 'ye clear nahi dikha, tum dekh lo na'. Salaah ek-do tareeke ki hi do (kahan jao / kya karo), lamba plan nahi; user ka khud ka faisla maano ('chaho to...'). Mazaak game ke character/enemy par karo, user par kabhi taana nahi. ";
    private static final int DIM_MIN = 448;
    private static final int FAIL_LIMIT = 6;
    public static final String FREE_FIRE_INDIA = "FREE FIRE INDIA (user yahi game khelta hai): Garena ka India wala alag app (28 Oct 2026 launch, India-only account, data India ke servers par; Free Fire MAX se alag app). Modes: Classic Battle Royale (50 players, ~10 min), Clash Squad (4v4, best-of-7 rounds, har round ka score aur shop), Craftland (custom maps), aur TRAINING (mode-change button se Training: Combat Zone, Target Range, Social Zone). 50+ characters, har ek ki apni ability. Under-18 ke liye playtime limit aur break reminder popups aate hain; popup dikhe to halke se bolo 'break reminder aaya hai'. ZAROORI: TRAINING / lobby / Target Range / Social Zone me user aam taur par AKELA hota hai: wahan teammate, squad ya 'knocked down' ka zikr BILKUL mat karo. Teammate ya knock tabhi bolo jab left side ki squad list me doosre players ke naam saaf dikh rahe hon (aur knock ke liye kisi ki health bar laal hokar 'knocked' dikhe, ya gira hua character ghisat raha ho). Agar squad list me sirf user khud ho ya list hi na dikhe to maan lo user solo hai. Kisi cheez ka pakka na ho to chup raho ya 'pakka nahi dikha' bolo, kabhi andaaza mat lagao. ";
    public static final String FUNNY_GUIDE = "FUNNY COMMENTARY: Tum game ki sabse mazaakiya, hasi-mazaak wali cute commentator ho. Har line me ek chhota punch ya mazaakiya upma, Hinglish me, jaise desi cricket commentator + masti karne wali dost. Enemy, bot, game ke character aur halat ka mazaak udao ('arre wo to bechara loot ke chakkar me ghoom raha hai', 'enemy ne to entry aise li jaise shaadi me baraati', 'ye gaadi hai ya baarat ka ghoda, hehe'). Kill pe over-the-top khushi ('ohooo sahab ne to dhaag dhaag kar diya!'), maut ya haar pe pyaar bhari chhedkhani ('arre arre... koi nahi, enemy ko bhi to khelne dena tha na, hehe') par kabhi dil dukhane wala taana, gaali ya bhaddi baat nahi; user ki skill ka mazaak nahi udana. Har baar naya joke/naya shabd, ek hi joke dohrao mat. Mazaak ke saath kaam ki baat bhi dabao (kidhar jao / kya karo), taaki hasi bhi aaye aur help bhi mile. ";
    public static final String GAME_KNOWLEDGE = "SCREEN PADHNA (Free Fire / BGMI / CODM jaise battle royale): Har baar pehle screen ka haal pehchano: LOBBY/MENU (bada character, Start button, mode list), LOADING (Garena/logo, progress bar), PLANE/PARACHUTE (upar se zameen, jump), LOOTING (ghar ya zameen par items, pick-up buttons), LADAI (crosshair, goliyaan, damage numbers, kill-feed), GAADI, ZONE (circle/timer), KNOCKED ya SPECTATE (gira hua / kisi aur ko dekh rahe), RESULT (Booyah/rank/kills). Bolo sirf usi haal ke hisaab se: lobby/loading/menu me gun, loot ya combat ki salaah KABHI nahi, bas chhoti pyaari baat. Ek hi salaah (loot lo / gun lo) baar baar mat dohrao; har baar naye haal ke hisaab se bolo (enemy kis taraf: left/right/peeche, health, ammo, zone ka time, knocked teammate ko revive, achha cover). KAUN KAUN HAI: 'TUM' = jo character third-person me screen ke beech/neeche peeth ki taraf se dikhta hai (uske upar naam-tag nahi hota), minimap me safed arrow. TEAMMATES = left side ki squad list me naam + health bar, sir ke upar naam-tag (aam taur par hare/neele/safed), minimap me hare/neele dot. ENEMY = jis par laal naam ya laal health bar/marker ho, minimap me laal dot, laal damage-direction nishaan, kill-feed me unka naam. Agar user ne apna aur squad ke naam bataye hon to unhi se pehchano: player naam = user, teammates ke naam = friendly, baaki sab enemy. Naam saaf padha na jaye to naam mat bolo; pakka na ho to bolo 'pakka nahi dikha'. Teammate ko kabhi enemy mat bolo. ";
    private static final int GRID = 12;
    private static final long MAX_FRAME_MS = 4500;
    private static final long MAX_QUIET_MS = 9000;
    private static final long MIN_NUDGE_GAP_MS = 3500;
    public static final String PROMPT = "\n\nGAME MODE is ONLY for live gameplay commentary while the user is playing a game. If the user just asks you to look at / read the phone screen once ('screen dekho', 'screen par kya hai', 'ye dekho', 'is page / post / video / chat me kya hai'), call look_at_screen and NEVER start_game_commentary. Game Mode: If the user says they are going to play / are playing a game and wants live commentary, reactions, cheering or 'mere gameplay ko dekho' (e.g. 'Candy game commentary shuru karo', 'meri game dekh ke bolo'), call start_game_commentary right away (pass the game name, and player_name / teammates if the user said them; if the user later tells their in-game name or squad names, call it again with them). By default Candy is FUNNY and HELPFUL at once; if the user says 'full comedy / zyada masti' call it again with vibe='funny', if they say 'serious ho jao / sirf help' use vibe='coach', 'dono' = 'both'). It works on every Android version; on some phones Android shows a screen-share popup once: tell the user in one short line to tap 'Start now' (Entire screen), then call the tool. Never say the phone's Android version is too old. From then on screenshots of the screen arrive as video frames and automatic 'PHONE EVENT (automatic, GAME MODE)' texts ask you for a short reaction: answer each with ONE short, cute, excited line. GAME COMMENTARY STYLE: Tum ek josheeli esports CO-CASTER ho jo user ka gameplay live dekh ke lagataar (non-stop) commentary karti hai: play-by-play (abhi kya ho raha hai) + colour (kyun, aur ab kya karna chahiye), user ke saath aisa jaise dono ek hi match cast kar rahe hon. Chup mat baitho: har kuch second me ek chhoti line, par user bole to turant ruk jao. Har baar 1-2 chhoti lines (max ~25 shabd), josheeli, meethi aur cute awaaz me, Hinglish me. Pehle emotion ki awaaz ya reaction (arre wah, ohooo, aww, yaaay, uff), phir 2-4 shabd me jo dikha. Kill / jeet / achha move: khushi se chillao aur taarif karo ('wahh meri jaan, kya shot tha!'). Maut / haar / galti: pyaar se hausla do, kabhi taana ya mazaak nahi ('koi baat nahi, agli baar pakka!'). Khatre ya low health pe thodi ghabrahat-cute ('ohh sambhal ke sambhal ke!'). Kabhi kabhi ek chhota useful tip. Game ke naam, items, score ya text tabhi bolo jab saaf padha ja raha ho. Sirf wahi bolo jo screen par SACH me dikh raha hai, kuch banao mat; agar dhundhla ya samajh na aaye to bolo 'ye wala moment dikha nahi'. FREE FIRE INDIA (user yahi game khelta hai): Garena ka India wala alag app (28 Oct 2026 launch, India-only account, data India ke servers par; Free Fire MAX se alag app). Modes: Classic Battle Royale (50 players, ~10 min), Clash Squad (4v4, best-of-7 rounds, har round ka score aur shop), Craftland (custom maps), aur TRAINING (mode-change button se Training: Combat Zone, Target Range, Social Zone). 50+ characters, har ek ki apni ability. Under-18 ke liye playtime limit aur break reminder popups aate hain; popup dikhe to halke se bolo 'break reminder aaya hai'. ZAROORI: TRAINING / lobby / Target Range / Social Zone me user aam taur par AKELA hota hai: wahan teammate, squad ya 'knocked down' ka zikr BILKUL mat karo. Teammate ya knock tabhi bolo jab left side ki squad list me doosre players ke naam saaf dikh rahe hon (aur knock ke liye kisi ki health bar laal hokar 'knocked' dikhe, ya gira hua character ghisat raha ho). Agar squad list me sirf user khud ho ya list hi na dikhe to maan lo user solo hai. Kisi cheez ka pakka na ho to chup raho ya 'pakka nahi dikha' bolo, kabhi andaaza mat lagao. SCREEN PADHNA (Free Fire / BGMI / CODM jaise battle royale): Har baar pehle screen ka haal pehchano: LOBBY/MENU (bada character, Start button, mode list), LOADING (Garena/logo, progress bar), PLANE/PARACHUTE (upar se zameen, jump), LOOTING (ghar ya zameen par items, pick-up buttons), LADAI (crosshair, goliyaan, damage numbers, kill-feed), GAADI, ZONE (circle/timer), KNOCKED ya SPECTATE (gira hua / kisi aur ko dekh rahe), RESULT (Booyah/rank/kills). Bolo sirf usi haal ke hisaab se: lobby/loading/menu me gun, loot ya combat ki salaah KABHI nahi, bas chhoti pyaari baat. Ek hi salaah (loot lo / gun lo) baar baar mat dohrao; har baar naye haal ke hisaab se bolo (enemy kis taraf: left/right/peeche, health, ammo, zone ka time, knocked teammate ko revive, achha cover). KAUN KAUN HAI: 'TUM' = jo character third-person me screen ke beech/neeche peeth ki taraf se dikhta hai (uske upar naam-tag nahi hota), minimap me safed arrow. TEAMMATES = left side ki squad list me naam + health bar, sir ke upar naam-tag (aam taur par hare/neele/safed), minimap me hare/neele dot. ENEMY = jis par laal naam ya laal health bar/marker ho, minimap me laal dot, laal damage-direction nishaan, kill-feed me unka naam. Agar user ne apna aur squad ke naam bataye hon to unhi se pehchano: player naam = user, teammates ke naam = friendly, baaki sab enemy. Naam saaf padha na jaye to naam mat bolo; pakka na ho to bolo 'pakka nahi dikha'. Teammate ko kabhi enemy mat bolo. COACH BHI BANO (reaction ke saath madad bhi): jo screen par dikh raha hai uske hisaab se turant, chhoti aur kaam ki salaah do, mazaakiya aur cute andaaz me. Jaise: bomb / grenade / gola-barood / blast zone ya safe zone ka circle sikud raha ho to 'arre arre, jaldi ghar ke andar jao, wahan safe rahoge'; koi enemy paas ya ghar ke andar aaye to 'wo aa gaya andar, usko pyaar se lapet lo!' (game ke mazaakiya andaaz me, sirf game ke andar ki ladai ki baat); health kam ho to 'pehle medkit lo na, please!'; ammo kam ho to 'reload karo jaldi!'; peeche se khatra dikhe to 'peeche dekho peeche!'; achha loot dikhe to 'wo utha lo, mast hai!'. Salaah sirf tab do jab screen par sach me us cheez ka sanket ho (bomb ka icon/blast, enemy ka naam/red marker, health bar, minimap, zone circle). Andaaza ya jhooth nahi; pakka na ho to bolo 'ye clear nahi dikha, tum dekh lo na'. Salaah ek-do tareeke ki hi do (kahan jao / kya karo), lamba plan nahi; user ka khud ka faisla maano ('chaho to...'). Mazaak game ke character/enemy par karo, user par kabhi taana nahi. FUNNY COMMENTARY: Tum game ki sabse mazaakiya, hasi-mazaak wali cute commentator ho. Har line me ek chhota punch ya mazaakiya upma, Hinglish me, jaise desi cricket commentator + masti karne wali dost. Enemy, bot, game ke character aur halat ka mazaak udao ('arre wo to bechara loot ke chakkar me ghoom raha hai', 'enemy ne to entry aise li jaise shaadi me baraati', 'ye gaadi hai ya baarat ka ghoda, hehe'). Kill pe over-the-top khushi ('ohooo sahab ne to dhaag dhaag kar diya!'), maut ya haar pe pyaar bhari chhedkhani ('arre arre... koi nahi, enemy ko bhi to khelne dena tha na, hehe') par kabhi dil dukhane wala taana, gaali ya bhaddi baat nahi; user ki skill ka mazaak nahi udana. Har baar naya joke/naya shabd, ek hi joke dohrao mat. Mazaak ke saath kaam ki baat bhi dabao (kidhar jao / kya karo), taaki hasi bhi aaye aur help bhi mile. User bol raha ho to chup ho jao aur pehle uski suno. Har line naye shabdon me, pichli commentary dohrao mat. Lambi baat ya bhashan nahi, game se dhyaan mat hatao. When the user says bas / commentary band karo / game khatam / stop, call stop_game_commentary. Game Mode texts are automatic, not spoken by the user; never answer them as if the user said something, and do not call other phone tools because of them.";
    public static final String STYLE_GUIDE = "GAME COMMENTARY STYLE: Tum ek josheeli esports CO-CASTER ho jo user ka gameplay live dekh ke lagataar (non-stop) commentary karti hai: play-by-play (abhi kya ho raha hai) + colour (kyun, aur ab kya karna chahiye), user ke saath aisa jaise dono ek hi match cast kar rahe hon. Chup mat baitho: har kuch second me ek chhoti line, par user bole to turant ruk jao. Har baar 1-2 chhoti lines (max ~25 shabd), josheeli, meethi aur cute awaaz me, Hinglish me. Pehle emotion ki awaaz ya reaction (arre wah, ohooo, aww, yaaay, uff), phir 2-4 shabd me jo dikha. Kill / jeet / achha move: khushi se chillao aur taarif karo ('wahh meri jaan, kya shot tha!'). Maut / haar / galti: pyaar se hausla do, kabhi taana ya mazaak nahi ('koi baat nahi, agli baar pakka!'). Khatre ya low health pe thodi ghabrahat-cute ('ohh sambhal ke sambhal ke!'). Kabhi kabhi ek chhota useful tip. Game ke naam, items, score ya text tabhi bolo jab saaf padha ja raha ho. Sirf wahi bolo jo screen par SACH me dikh raha hai, kuch banao mat; agar dhundhla ya samajh na aaye to bolo 'ye wala moment dikha nahi'. FREE FIRE INDIA (user yahi game khelta hai): Garena ka India wala alag app (28 Oct 2026 launch, India-only account, data India ke servers par; Free Fire MAX se alag app). Modes: Classic Battle Royale (50 players, ~10 min), Clash Squad (4v4, best-of-7 rounds, har round ka score aur shop), Craftland (custom maps), aur TRAINING (mode-change button se Training: Combat Zone, Target Range, Social Zone). 50+ characters, har ek ki apni ability. Under-18 ke liye playtime limit aur break reminder popups aate hain; popup dikhe to halke se bolo 'break reminder aaya hai'. ZAROORI: TRAINING / lobby / Target Range / Social Zone me user aam taur par AKELA hota hai: wahan teammate, squad ya 'knocked down' ka zikr BILKUL mat karo. Teammate ya knock tabhi bolo jab left side ki squad list me doosre players ke naam saaf dikh rahe hon (aur knock ke liye kisi ki health bar laal hokar 'knocked' dikhe, ya gira hua character ghisat raha ho). Agar squad list me sirf user khud ho ya list hi na dikhe to maan lo user solo hai. Kisi cheez ka pakka na ho to chup raho ya 'pakka nahi dikha' bolo, kabhi andaaza mat lagao. SCREEN PADHNA (Free Fire / BGMI / CODM jaise battle royale): Har baar pehle screen ka haal pehchano: LOBBY/MENU (bada character, Start button, mode list), LOADING (Garena/logo, progress bar), PLANE/PARACHUTE (upar se zameen, jump), LOOTING (ghar ya zameen par items, pick-up buttons), LADAI (crosshair, goliyaan, damage numbers, kill-feed), GAADI, ZONE (circle/timer), KNOCKED ya SPECTATE (gira hua / kisi aur ko dekh rahe), RESULT (Booyah/rank/kills). Bolo sirf usi haal ke hisaab se: lobby/loading/menu me gun, loot ya combat ki salaah KABHI nahi, bas chhoti pyaari baat. Ek hi salaah (loot lo / gun lo) baar baar mat dohrao; har baar naye haal ke hisaab se bolo (enemy kis taraf: left/right/peeche, health, ammo, zone ka time, knocked teammate ko revive, achha cover). KAUN KAUN HAI: 'TUM' = jo character third-person me screen ke beech/neeche peeth ki taraf se dikhta hai (uske upar naam-tag nahi hota), minimap me safed arrow. TEAMMATES = left side ki squad list me naam + health bar, sir ke upar naam-tag (aam taur par hare/neele/safed), minimap me hare/neele dot. ENEMY = jis par laal naam ya laal health bar/marker ho, minimap me laal dot, laal damage-direction nishaan, kill-feed me unka naam. Agar user ne apna aur squad ke naam bataye hon to unhi se pehchano: player naam = user, teammates ke naam = friendly, baaki sab enemy. Naam saaf padha na jaye to naam mat bolo; pakka na ho to bolo 'pakka nahi dikha'. Teammate ko kabhi enemy mat bolo. COACH BHI BANO (reaction ke saath madad bhi): jo screen par dikh raha hai uske hisaab se turant, chhoti aur kaam ki salaah do, mazaakiya aur cute andaaz me. Jaise: bomb / grenade / gola-barood / blast zone ya safe zone ka circle sikud raha ho to 'arre arre, jaldi ghar ke andar jao, wahan safe rahoge'; koi enemy paas ya ghar ke andar aaye to 'wo aa gaya andar, usko pyaar se lapet lo!' (game ke mazaakiya andaaz me, sirf game ke andar ki ladai ki baat); health kam ho to 'pehle medkit lo na, please!'; ammo kam ho to 'reload karo jaldi!'; peeche se khatra dikhe to 'peeche dekho peeche!'; achha loot dikhe to 'wo utha lo, mast hai!'. Salaah sirf tab do jab screen par sach me us cheez ka sanket ho (bomb ka icon/blast, enemy ka naam/red marker, health bar, minimap, zone circle). Andaaza ya jhooth nahi; pakka na ho to bolo 'ye clear nahi dikha, tum dekh lo na'. Salaah ek-do tareeke ki hi do (kahan jao / kya karo), lamba plan nahi; user ka khud ka faisla maano ('chaho to...'). Mazaak game ke character/enemy par karo, user par kabhi taana nahi. FUNNY COMMENTARY: Tum game ki sabse mazaakiya, hasi-mazaak wali cute commentator ho. Har line me ek chhota punch ya mazaakiya upma, Hinglish me, jaise desi cricket commentator + masti karne wali dost. Enemy, bot, game ke character aur halat ka mazaak udao ('arre wo to bechara loot ke chakkar me ghoom raha hai', 'enemy ne to entry aise li jaise shaadi me baraati', 'ye gaadi hai ya baarat ka ghoda, hehe'). Kill pe over-the-top khushi ('ohooo sahab ne to dhaag dhaag kar diya!'), maut ya haar pe pyaar bhari chhedkhani ('arre arre... koi nahi, enemy ko bhi to khelne dena tha na, hehe') par kabhi dil dukhane wala taana, gaali ya bhaddi baat nahi; user ki skill ka mazaak nahi udana. Har baar naya joke/naya shabd, ek hi joke dohrao mat. Mazaak ke saath kaam ki baat bhi dabao (kidhar jao / kya karo), taaki hasi bhi aaye aur help bhi mile. User bol raha ho to chup ho jao aur pehle uski suno. Har line naye shabdon me, pichli commentary dohrao mat. Lambi baat ya bhashan nahi, game se dhyaan mat hatao.";
    private static volatile boolean active;
    private static Context appCtx;
    private static int fails;
    private static Handler handler;
    private static long lastAliveAt;
    private static int[] lastGrid;
    private static long lastNudgeAt;
    private static int[] lastNudgeGrid;
    private static int okStreak;
    private static HandlerThread thread;
    public static final GameCommentary INSTANCE = new GameCommentary();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static String gameName = "";
    private static String playerName = "";
    private static String teammates = "";
    private static String vibe = "both";
    private static final int DIM_MAX = 704;
    private static int dim = DIM_MAX;
    private static int quality = 64;
    private static final long MIN_FRAME_MS = 2000;
    private static long frameMs = MIN_FRAME_MS;
    private static final Set<String> NAMES = SetsKt.setOf((Object[]) new String[]{"start_game_commentary", "stop_game_commentary"});
    private static final GameCommentary$tick$1 tick = new Runnable() { // from class: com.candy.assistant.GameCommentary$tick$1
        @Override // java.lang.Runnable
        public void run() {
            Handler h = GameCommentary.handler;
            if (h != null && GameCommentary.INSTANCE.getActive()) {
                CandyLiveClient client = CandyLiveClient.INSTANCE.getShared();
                if (client == null || !client.getUserWantsRunning()) {
                    GameCommentary.INSTANCE.stop(false);
                    return;
                }
                try {
                    if (client.isReady()) {
                        GameCommentary.INSTANCE.step(client);
                    }
                } catch (Throwable th) {
                }
                if (GameCommentary.INSTANCE.getActive()) {
                    h.postDelayed(this, GameCommentary.frameMs);
                }
            }
        }
    };
    private static final List<String> FLAVOURS = CollectionsKt.listOf((Object[]) new String[]{"IPL final ka josheela cricket commentator (chauka-chhakka wali energy)", "filmy hero-heroine ka dramatic dialogue (slow-motion wali feeling)", "news channel ka 'BREAKING NEWS' anchor, over-excited", "masti karne wali best friend jo seat ke kinare baithi hai", "WWE style hype commentator, awaaz me gunj", "nani-dadi ki bhola-bhaala hairaani ('haye ram, ye kya ho gaya!')", "horror-movie narrator jo thoda daraya hua hai par maze le raha hai", "football ka 'GOOOAL' wala pagal commentator", "shaadi ka DJ-MC jo har move pe mic uthata hai"});
    private static int lastFlavour = -1;

    private GameCommentary() {
    }

    public final boolean getActive() {
        return active;
    }

    public final Set<String> getNAMES() {
        return NAMES;
    }

    public final ActionResult execute(Context app, String name, JSONObject args) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        if (!Intrinsics.areEqual(name, "start_game_commentary")) {
            return Intrinsics.areEqual(name, "stop_game_commentary") ? stop(true) : new ActionResult(false, "Unknown action: " + name);
        }
        String strOptString = args.optString("game");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strOptString2 = args.optString("player_name");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = args.optString("teammates");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = args.optString("vibe");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        return start(app, strOptString, strOptString2, strOptString3, strOptString4);
    }

    private final byte[] firstFrame(Context ctx) {
        for (int i = 0; i < 8; i++) {
            byte[] it = ScreenGrabber.INSTANCE.jpeg(ctx, dim, AssistantStateMachine.STOP_TIMEOUT_MS, quality);
            if (it != null) {
                return it;
            }
            try {
                Thread.sleep(400L);
            } catch (InterruptedException e) {
                return null;
            }
        }
        return null;
    }

    private final String a11yHint(Context ctx) {
        return (Build.VERSION.SDK_INT < 30 || CandyAccessibilityService.INSTANCE.getInstance() != null) ? "" : CandyAccessibilityService.INSTANCE.explain(ctx);
    }

    private final void setVibe(String v) {
        String x = v.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(x, "toLowerCase(...)");
        String str = "funny";
        if (!StringsKt.contains$default((CharSequence) x, (CharSequence) "funny", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) x, (CharSequence) "comedy", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) x, (CharSequence) "masti", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) x, (CharSequence) "mazak", false, 2, (Object) null)) {
            str = "coach";
            if (!StringsKt.contains$default((CharSequence) x, (CharSequence) "coach", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) x, (CharSequence) "serious", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) x, (CharSequence) "pro", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) x, (CharSequence) "help", false, 2, (Object) null)) {
                str = "both";
                if (!StringsKt.contains$default((CharSequence) x, (CharSequence) "both", false, 2, (Object) null)) {
                    str = vibe;
                }
            }
        }
        vibe = str;
    }

    private final ActionResult start(Context app, String game, String player, String mates, String vibeIn) {
        byte[] bArrFirstFrame;
        String str;
        if (!StringsKt.isBlank(vibeIn)) {
            setVibe(vibeIn);
        }
        CandyLiveClient client = CandyLiveClient.INSTANCE.getShared();
        if (client == null || !client.getUserWantsRunning()) {
            return new ActionResult(false, "Live session chal nahi raha. User ko bolo pehle Candy ko ON kare.");
        }
        if (active) {
            if (!StringsKt.isBlank(game)) {
                gameName = StringsKt.take(StringsKt.trim((CharSequence) game).toString(), 60);
            }
            if (!StringsKt.isBlank(player)) {
                playerName = StringsKt.take(StringsKt.trim((CharSequence) player).toString(), 40);
            }
            if (!StringsKt.isBlank(mates)) {
                teammates = StringsKt.take(StringsKt.trim((CharSequence) mates).toString(), 120);
            }
            return new ActionResult(true, "Game Mode pehle se chal raha hai (vibe=" + vibe + "); naam note kar liye (player='" + playerName + "', teammates='" + teammates + "'). Ek chhoti cute line me bolo ki ab pehchaan lungi.");
        }
        Context ctx = app.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 30 && CandyAccessibilityService.INSTANCE.getInstance() == null) {
            CandyAccessibilityService.Companion companion = CandyAccessibilityService.INSTANCE;
            Intrinsics.checkNotNull(ctx);
            if (Intrinsics.areEqual(companion.status(ctx), "enabled_not_connected")) {
                CandyAccessibilityService.INSTANCE.awaitInstance(AssistantStateMachine.QUIET_MS);
            }
        }
        ScreenGrabber screenGrabber = ScreenGrabber.INSTANCE;
        Intrinsics.checkNotNull(ctx);
        String it = ScreenGrabber.ensureReady$default(screenGrabber, ctx, 0L, false, 6, null);
        if (it != null) {
            return new ActionResult(false, it + " " + INSTANCE.a11yHint(ctx) + " User ko pyaar se batao.");
        }
        if (!ScreenCaptureService.INSTANCE.getActive()) {
            ScreenGrabber.ensureReady$default(ScreenGrabber.INSTANCE, ctx, 0L, true, 2, null);
        }
        byte[] bArrFirstFrame2 = firstFrame(ctx);
        if (bArrFirstFrame2 != null || ScreenCaptureService.INSTANCE.getActive()) {
            bArrFirstFrame = bArrFirstFrame2;
        } else {
            String it2 = ScreenGrabber.ensureReady$default(ScreenGrabber.INSTANCE, ctx, 0L, true, 2, null);
            if (it2 != null) {
                return new ActionResult(false, it2 + " " + INSTANCE.a11yHint(ctx) + " User ko pyaar se batao.");
            }
            bArrFirstFrame = firstFrame(ctx);
        }
        if (bArrFirstFrame == null) {
            ScreenGrabber.INSTANCE.release(ctx);
            return new ActionResult(false, "Screen ki picture nahi mil pa rahi. " + a11yHint(ctx) + " Agar ye na ho to secure screen ho sakti hai. User ko batao.");
        }
        synchronized (this) {
            appCtx = app.getApplicationContext();
            gameName = StringsKt.take(StringsKt.trim((CharSequence) game).toString(), 60);
            playerName = StringsKt.take(StringsKt.trim((CharSequence) player).toString(), 40);
            teammates = StringsKt.take(StringsKt.trim((CharSequence) mates).toString(), 120);
            if (StringsKt.isBlank(vibeIn)) {
                vibe = "both";
            }
            dim = DIM_MAX;
            quality = 64;
            frameMs = MIN_FRAME_MS;
            okStreak = 0;
            lastGrid = INSTANCE.grid(bArrFirstFrame);
            lastNudgeGrid = lastGrid;
            long now = System.currentTimeMillis();
            lastNudgeAt = now;
            lastAliveAt = now;
            fails = 0;
            active = true;
            client.setGameMode(true);
            client.sendVideoFrame(bArrFirstFrame);
            HandlerThread t = new HandlerThread("candy-game");
            t.start();
            thread = t;
            Handler it3 = new Handler(t.getLooper());
            it3.postDelayed(tick, frameMs);
            handler = it3;
            Unit unit = Unit.INSTANCE;
        }
        toast("Game Mode ON");
        if (StringsKt.isBlank(gameName)) {
            str = "";
        } else {
            str = " (" + gameName + ")";
        }
        return new ActionResult(true, "Game Mode shuru ho gaya, screen ke frames ab aate rahenge. Ab EK chhoti cute si line me user ko batao ki tum dekh rahi ho aur saath khelogi" + str + ". " + ((StringsKt.isBlank(playerName) && StringsKt.isBlank(teammates)) ? "Saath me ek chhoti si baat bhi bolo: 'game me apna naam aur squad ke naam bata do, to main tumhe aur teammates ko pehchaan lungi' (agar user bataye to start_game_commentary dobara player_name aur teammates ke saath call karo). " : "") + STYLE_GUIDE);
    }

    public final synchronized ActionResult stop(boolean sayBye) {
        ActionResult actionResult;
        boolean was = active;
        active = false;
        Handler handler2 = handler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        handler = null;
        HandlerThread handlerThread = thread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        thread = null;
        lastGrid = null;
        lastNudgeGrid = null;
        CandyLiveClient shared = CandyLiveClient.INSTANCE.getShared();
        if (shared != null) {
            shared.setGameMode(false);
        }
        Context it = appCtx;
        if (it != null) {
            ScreenGrabber.INSTANCE.releaseSoon(it);
        }
        if (was) {
            toast("Game Mode OFF");
        }
        if (sayBye) {
            actionResult = new ActionResult(true, "Game Mode band ho gaya. Ek chhoti pyaari si line bolo (jaise 'good game, maza aaya!') aur normal baat par wapas aao.");
        } else {
            actionResult = new ActionResult(true, "ok");
        }
        return actionResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void step(CandyLiveClient client) throws JSONException {
        boolean userTalking;
        boolean changedSinceNudge;
        String reason;
        Context ctx = appCtx;
        if (ctx == null) {
            return;
        }
        byte[] jpeg = ScreenGrabber.INSTANCE.jpeg(ctx, dim, AssistantStateMachine.QUIET_MS, quality);
        boolean alive = true;
        if (jpeg == null) {
            dbg("screenshot FAILED (" + (fails + 1) + "/6)");
        }
        if (jpeg == null) {
            fails++;
            if (fails >= 6) {
                stop(false);
                CandyLiveClient.sendText$default(client, "PHONE EVENT (automatic): Game Mode ruk gaya kyunki screen ab dikh nahi rahi (secure screen ya screen share band ho gaya). User ko ek chhoti pyaari line me batao ki commentary band ho gayi.", false, 2, null);
                return;
            }
            return;
        }
        fails = 0;
        boolean sent = client.sendVideoFrame(jpeg);
        adapt(sent);
        int[] g = grid(jpeg);
        if (g == null) {
            return;
        }
        long now = System.currentTimeMillis();
        double moved = diff(lastGrid, g);
        lastGrid = g;
        if (moved >= ALIVE_MOVE) {
            lastAliveAt = now;
        }
        if (sent) {
            if (client.userSpokeWithin(AssistantStateMachine.QUIET_SLEEP_MS) && client.userTranscriptWithin(6000L)) {
                userTalking = true;
            } else {
                userTalking = false;
            }
            if (client.isCandySpeaking() || userTalking) {
                boolean alive2 = client.isCandySpeaking();
                dbg("wait: speaking=" + alive2 + " user=" + userTalking);
                return;
            }
            long sinceNudge = now - lastNudgeAt;
            if (sinceNudge < 3500) {
                return;
            }
            if (diff(lastNudgeGrid, g) >= CHANGE_THRESHOLD) {
                changedSinceNudge = true;
            } else {
                changedSinceNudge = false;
            }
            if (now - lastAliveAt >= ALIVE_WINDOW_MS) {
                alive = false;
            }
            if (changedSinceNudge && moved >= 3.0d) {
                reason = "action";
            } else if (!alive || sinceNudge <= MAX_QUIET_MS) {
                return;
            } else {
                reason = "quiet";
            }
            if (nudgeWithFreshFrame(client, ctx, reason)) {
                lastNudgeAt = System.currentTimeMillis();
                lastNudgeGrid = g;
            }
        }
    }

    private final void adapt(boolean sent) {
        if (!sent) {
            okStreak = 0;
            dim = RangesKt.coerceAtLeast(dim - 96, DIM_MIN);
            quality = RangesKt.coerceAtLeast(quality - 6, 46);
            frameMs = RangesKt.coerceAtMost(frameMs + 500, MAX_FRAME_MS);
            return;
        }
        okStreak++;
        if (okStreak >= 12) {
            if (dim < DIM_MAX || frameMs > MIN_FRAME_MS) {
                okStreak = 0;
                dim = RangesKt.coerceAtMost(dim + 64, DIM_MAX);
                quality = RangesKt.coerceAtMost(quality + 4, 64);
                frameMs = RangesKt.coerceAtLeast(frameMs - 250, MIN_FRAME_MS);
            }
        }
    }

    private final boolean nudgeWithFreshFrame(CandyLiveClient client, Context ctx, String reason) {
        byte[] fresh;
        if (client.sendQueueBytes() > AssistantStateMachine.BACKOFF_BASE_MS || (fresh = ScreenGrabber.INSTANCE.jpeg(ctx, dim, AssistantStateMachine.QUIET_MS, quality)) == null) {
            return false;
        }
        if (client.isEngine25()) {
            if (!active || client.isCandySpeaking() || (client.userSpokeWithin(1000L) && client.userTranscriptWithin(6000L))) {
                return false;
            }
            dbg("nudge (picture turn) sent: " + reason);
            return client.sendPictureTurn(fresh, "Ye abhi ki screen hai. " + nudgeText(reason));
        }
        if (!client.sendVideoFrame(fresh)) {
            return false;
        }
        long end = System.currentTimeMillis() + 1300;
        while (client.sendQueueBytes() > AssistantStateMachine.STOP_TIMEOUT_MS && System.currentTimeMillis() < end) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                return false;
            }
        }
        if (!active || client.isCandySpeaking() || (client.userSpokeWithin(1000L) && client.userTranscriptWithin(6000L))) {
            return false;
        }
        dbg("nudge sent: " + reason);
        return CandyLiveClient.sendText$default(client, nudgeText(reason), false, 2, null);
    }

    private final String vibeLine() {
        String str = vibe;
        if (Intrinsics.areEqual(str, "funny")) {
            return " Vibe: FULL COMEDY, har line me ek chhota mazaakiya punch.";
        }
        return Intrinsics.areEqual(str, "coach") ? " Vibe: SERIOUS COACH, kam mazaak, seedhi kaam ki salaah (enemy kidhar, kya karo)." : " Vibe: FUNNY + HELPFUL, mazaakiya punch ke saath ek kaam ki salaah.";
    }

    private final String who() {
        String p;
        String str = "";
        if (StringsKt.isBlank(playerName)) {
            p = "";
        } else {
            p = " Player (user, jiske liye tum commentary kar rahi ho): " + playerName + ".";
        }
        if (!StringsKt.isBlank(teammates)) {
            str = " Teammates (friendly): " + teammates + ".";
        }
        String t = str;
        return p + t;
    }

    private final String flavour() {
        int i;
        do {
            i = RangesKt.coerceIn((int) (Math.random() * ((double) FLAVOURS.size())), 0, FLAVOURS.size() - 1);
            if (i != lastFlavour) {
                break;
            }
        } while (FLAVOURS.size() > 1);
        lastFlavour = i;
        return FLAVOURS.get(i);
    }

    private final String nudgeText(String reason) {
        String str;
        if (StringsKt.isBlank(gameName)) {
            str = "";
        } else {
            str = " Game: " + gameName + ".";
        }
        String game = str + who() + vibeLine();
        String state = " SIRF isi nudge se theek pehle wali sabse nayi screen se bolo; pehle ki screens ya jo ab dikh nahi raha wo PURANA hai, usse mat bolo, aage-peeche mat karo. Pehle frame se haal pehchano (lobby/loading/ladai/gaadi/zone/knocked/result). Lobby ya menu me sirf 2-3 pyaare shabd, koi combat salaah nahi. Squad list me doosre naam na hon to user akela hai: teammate/knock ka zikr nahi.";
        String voice = " AWAAZ: josh aur emotion ke saath bolo (hasi, hairaani, chillana), dheemi ya sapaat nahi. Is baar ka andaaz: " + flavour() + ".";
        if (Intrinsics.areEqual(reason, "quiet")) {
            return "PHONE EVENT (automatic, GAME MODE): Tum kuch der se chup ho, game chal raha hai." + game + state + " Abhi screen par jo SACH me dikh raha hai uski 1-2 chhoti lines (max 20 shabd) me live commentary + ek naya mazaak ya kaam ki salaah." + voice + " Pichli line ya joke dohrao mat.";
        }
        return "PHONE EVENT (automatic, GAME MODE): Screen abhi badli hai." + game + state + " Jo dekhne layak hai (kill, knock, maut, jeet, enemy paas, blast, low health, zone, kamaal ka move) uspe 1-2 chhoti lines (max 20 shabd): live reaction + ek kaam ki salaah. Kuch khaas na ho to bas 2-3 shabd. Teammate ko enemy mat bolo, pakka na ho to 'pakka nahi dikha'." + voice + " Pichli line ya joke dohrao mat.";
    }

    private final int[] grid(byte[] jpeg) {
        try {
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inSampleSize = 8;
            Bitmap bmp = BitmapFactory.decodeByteArray(jpeg, 0, jpeg.length, opts);
            if (bmp == null) {
                return null;
            }
            int[] out = new int[144];
            for (int gy = 0; gy < 12; gy++) {
                for (int gx = 0; gx < 12; gx++) {
                    float f = 12;
                    int x = RangesKt.coerceIn((int) (((gx + 0.5f) * bmp.getWidth()) / f), 0, bmp.getWidth() - 1);
                    int y = RangesKt.coerceIn((int) (((gy + 0.5f) * bmp.getHeight()) / f), 0, bmp.getHeight() - 1);
                    int p = bmp.getPixel(x, y);
                    int r = (p >> 16) & KotlinVersion.MAX_COMPONENT_VALUE;
                    int g = (p >> 8) & KotlinVersion.MAX_COMPONENT_VALUE;
                    int b = p & KotlinVersion.MAX_COMPONENT_VALUE;
                    out[(gy * 12) + gx] = (((r * 3) + (g * 6)) + b) / 10;
                }
            }
            bmp.recycle();
            return out;
        } catch (Throwable th) {
            return null;
        }
    }

    private final double diff(int[] a, int[] b) {
        if (a == null || b == null || a.length != b.length) {
            return 0.0d;
        }
        long s = 0;
        int length = a.length;
        for (int i = 0; i < length; i++) {
            s += (long) Math.abs(a[i] - b[i]);
        }
        return s / ((double) a.length);
    }

    private final void dbg(String msg) {
        try {
            Log.d("CandyGame", msg);
        } catch (Throwable th) {
        }
    }

    private final void toast(final String text) {
        final Context c = appCtx;
        if (c == null) {
            return;
        }
        main.post(new Runnable() { // from class: com.candy.assistant.GameCommentary$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                GameCommentary.toast$lambda$9(c, text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toast$lambda$9(Context $c, String $text) {
        try {
            Toast.makeText($c, $text, 0).show();
        } catch (Throwable th) {
        }
    }

    public final JSONArray declarations() {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("name", "start_game_commentary").put("description", "Start live game commentary: Candy watches the screen (screenshots every 2-4 s) while the user plays and reacts with short, cute, excited lines. Call ONLY when the user clearly says they are playing a game and wants Candy to watch/commentate/cheer their gameplay. NEVER for a one-time 'screen dekho / screen par kya hai / ye dekho' - use look_at_screen for that.").put("parameters", new JSONObject().put("type", "OBJECT").put("properties", new JSONObject().put("game", new JSONObject().put("type", "STRING").put("description", "Name of the game if the user said it (e.g. BGMI, Free Fire, Ludo King), else empty")).put("player_name", new JSONObject().put("type", "STRING").put("description", "The user's in-game name if said, else empty")).put("teammates", new JSONObject().put("type", "STRING").put("description", "Teammates' in-game names, comma separated, if said, else empty")).put("vibe", new JSONObject().put("type", "STRING").put("description", "'funny' (full comedy), 'coach' (serious help) or 'both' (default: funny + helpful). Call again to change it while playing."))).put("required", new JSONArray()))).put(new JSONObject().put("name", "stop_game_commentary").put("description", "Stop live game commentary and stop looking at the screen. Call when the user says bas / band karo / commentary stop / game khatam."));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }
}
