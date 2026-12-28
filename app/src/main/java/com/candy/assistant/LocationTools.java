package com.candy.assistant;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.AccessibilityNodeInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LocationTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000e\u0018\u0000 O2\u00020\u0001:\u0001OB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\n\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0003J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J\u0018\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\fH\u0002J\b\u0010\"\u001a\u00020\nH\u0002J\u0015\u0010#\u001a\n %*\u0004\u0018\u00010$0$H\u0002¢\u0006\u0002\u0010&J\u0018\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\fH\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002J \u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u0017H\u0002J\u0010\u0010/\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u00100\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\fH\u0002J\u0010\u00103\u001a\u00020\n2\u0006\u0010,\u001a\u00020\fH\u0002J\u0010\u00104\u001a\u00020\f2\u0006\u00105\u001a\u00020\fH\u0002J \u00106\u001a\u00020\n2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\fH\u0002J \u0010:\u001a\u00020\n2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\f2\u0006\u0010;\u001a\u00020<H\u0002J=\u0010=\u001a\u00020\u00172\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\f2\u0012\u0010A\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0B\"\u00020\f2\b\b\u0002\u0010C\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010DJ\u0010\u0010E\u001a\u00020\u00172\u0006\u0010>\u001a\u00020?H\u0002J(\u0010F\u001a\u00020\n2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\f2\u0006\u0010G\u001a\u00020\f2\u0006\u0010H\u001a\u00020<H\u0002J\u0018\u0010I\u001a\u00020\n2\u0006\u0010>\u001a\u00020?2\u0006\u00108\u001a\u00020\fH\u0002J\u0018\u0010J\u001a\u00020\n2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\fH\u0002J\u0015\u0010K\u001a\n %*\u0004\u0018\u00010$0$H\u0002¢\u0006\u0002\u0010&J\u0010\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\fH\u0002J\b\u0010N\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/candy/assistant/LocationTools;", "", "context", "Landroid/content/Context;", "ex", "Lcom/candy/assistant/ActionExecutor;", "<init>", "(Landroid/content/Context;Lcom/candy/assistant/ActionExecutor;)V", AssistantState.OWNER_APP, "ok", "Lcom/candy/assistant/ActionResult;", "m", "", "fail", "execute", "name", "args", "Lorg/json/JSONObject;", "AuthGateRun", "reason", "block", "Lkotlin/Function0;", "hasPermission", "", "ensurePermission", "currentLocation", "Landroid/location/Location;", "timeoutMs", "", "address", "l", "link", "locationText", "intro", "myLocation", "placesPrefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "()Landroid/content/SharedPreferences;", "savePlace", "nameRaw", "addressRaw", "savedPlace", "navigate", "placeRaw", "modeRaw", "avoidTolls", "modeLabel", "travelMode", "nearby", "categoryRaw", "distanceTo", "appKind", "raw", "sendLocationMessage", "appRaw", "contact", "message", "sendLiveLocation", "minutesRaw", "", "clickText", "svc", "Lcom/candy/assistant/CandyAccessibilityService;", "pkg", "labels", "", "wait", "(Lcom/candy/assistant/CandyAccessibilityService;Ljava/lang/String;[Ljava/lang/String;J)Z", "permissionDialogOpen", "whatsappLive", "who", "minutes", "messengerLive", "stopLiveLocation", "emergencyPrefs", "setEmergency", "namesRaw", "sendEmergency", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
public final class LocationTools {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> NAMES = SetsKt.setOf((Object[]) new String[]{"get_my_location", "distance_to", "nearby_search", "save_place", "set_emergency_contact", "send_location_message", "send_live_location", "stop_live_location", "send_emergency_location"});
    public static final String PROMPT = "\n\nLOCATION TOOLS: When the user asks to send their live location to someone (WhatsApp / WhatsApp Business / Messenger), call send_live_location right away (default app whatsapp, default 60 minutes; if the contact name was not clearly heard ask once). 'meri location bhejo' without 'live' = send_location_message. 'Delhi / Kerala / Gujarat jana hai' or 'yahan se X jana hai, live location set karo' = navigate_to (live Maps route from where the user is); you can NOT fake or change the phone's GPS location, say so if asked. Say a short confirmation only after the result is ok; if it fails, explain the reason simply.";
    private final Context app;
    private final Context context;
    private final ActionExecutor ex;

    public LocationTools(Context context, ActionExecutor ex) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.context = context;
        this.ex = ex;
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.app = applicationContext;
    }

    private final ActionResult ok(String m) {
        return new ActionResult(true, m);
    }

    private final ActionResult fail(String m) {
        return new ActionResult(false, m);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ActionResult execute(String name, final JSONObject args) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        switch (name.hashCode()) {
            case -2065759873:
                if (name.equals("get_my_location")) {
                    return myLocation();
                }
                break;
            case -724605179:
                if (name.equals("distance_to")) {
                    String strOptString = args.optString("place");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    return distanceTo(strOptString);
                }
                break;
            case -269920940:
                if (name.equals("send_location_message")) {
                    return AuthGateRun("Location bhejna", new Function0() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LocationTools.execute$lambda$0(this.f$0, args);
                        }
                    });
                }
                break;
            case -3523736:
                if (name.equals("nearby_search")) {
                    String strOptString2 = args.optString("category");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    return nearby(strOptString2);
                }
                break;
            case 172562475:
                if (name.equals("stop_live_location")) {
                    String strOptString3 = args.optString(AssistantState.OWNER_APP);
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String strOptString4 = args.optString("contact_name");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    return stopLiveLocation(strOptString3, strOptString4);
                }
                break;
            case 947535153:
                if (name.equals("send_live_location")) {
                    return AuthGateRun("Live location bhejna", new Function0() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LocationTools.execute$lambda$1(this.f$0, args);
                        }
                    });
                }
                break;
            case 1350088890:
                if (name.equals("send_emergency_location")) {
                    return AuthGateRun("Emergency location bhejna", new Function0() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return this.f$0.sendEmergency();
                        }
                    });
                }
                break;
            case 1409625029:
                if (name.equals("save_place")) {
                    String strOptString5 = args.optString("name");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    String strOptString6 = args.optString("address");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    return savePlace(strOptString5, strOptString6);
                }
                break;
            case 1635025109:
                if (name.equals("set_emergency_contact")) {
                    String strOptString7 = args.optString("contact_names");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    return setEmergency(strOptString7);
                }
                break;
            case 1907960841:
                if (name.equals("navigate_to")) {
                    String strOptString8 = args.optString("place");
                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                    String strOptString9 = args.optString("mode");
                    Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                    return navigate(strOptString8, strOptString9, args.optBoolean("avoid_tolls", false));
                }
                break;
        }
        return fail("Unknown location action: " + name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionResult execute$lambda$0(LocationTools this$0, JSONObject $args) {
        String strOptString = $args.optString(AssistantState.OWNER_APP);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strOptString2 = $args.optString("contact_name");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = $args.optString("message");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        return this$0.sendLocationMessage(strOptString, strOptString2, strOptString3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionResult execute$lambda$1(LocationTools this$0, JSONObject $args) {
        String strOptString = $args.optString(AssistantState.OWNER_APP);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strOptString2 = $args.optString("contact_name");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        return this$0.sendLiveLocation(strOptString, strOptString2, $args.optInt("duration_minutes", 60));
    }

    private final ActionResult AuthGateRun(String reason, Function0<ActionResult> block) {
        return AuthGate.INSTANCE.require(this.app, reason) ? block.invoke() : fail("Fingerprint/PIN verify nahi hua, isliye '" + reason + "' NAHI kiya. User ko batao.");
    }

    private final boolean hasPermission() {
        return this.app.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 || this.app.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    private final ActionResult ensurePermission() {
        if (hasPermission()) {
            return null;
        }
        Context context = this.context;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            final Activity act = activity;
            act.runOnUiThread(new Runnable() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    LocationTools.ensurePermission$lambda$4$lambda$3(act);
                }
            });
        }
        return fail("Location permission chahiye. Maine permission popup dikha diya hai; user Allow kare aur command dobara bole.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensurePermission$lambda$4$lambda$3(Activity $act) {
        try {
            $act.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 94);
        } catch (Exception e) {
        }
    }

    static /* synthetic */ Location currentLocation$default(LocationTools locationTools, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 9000;
        }
        return locationTools.currentLocation(j);
    }

    /* JADX WARN: Code duplicated, block: B:81:0x014d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0153  */
    /* JADX WARN: Code duplicated, block: B:87:0x0162  */
    /* JADX WARN: Code duplicated, block: B:88:0x0164  */
    /* JADX WARN: Code duplicated, block: B:90:0x0167  */
    /* JADX WARN: Multi-variable type inference failed */
    private final Location currentLocation(long timeoutMs) throws Throwable {
        boolean z;
        Ref.ObjectRef fresh;
        Throwable th;
        Location it;
        boolean zIsProviderEnabled;
        Object systemService = this.app.getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            return null;
        }
        LocationManager lm = locationManager;
        Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{"gps", "network"});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            try {
                zIsProviderEnabled = lm.isProviderEnabled(it2);
            } catch (Exception e) {
                zIsProviderEnabled = false;
            }
            if (zIsProviderEnabled) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable enabled = (List) destination$iv$iv;
        Location it3 = null;
        for (String p : CollectionsKt.plus((Collection<? extends String>) enabled, "passive")) {
            try {
                Location it4 = lm.getLastKnownLocation(p);
                if (it4 != null) {
                    if (it3 == null || it4.getTime() > it3.getTime()) {
                        it3 = it4;
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e2) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        long now = System.currentTimeMillis();
        if (it3 != null && now - it3.getTime() < ConfirmationGate.TIMEOUT_MS) {
            return it3;
        }
        if (!((Collection) enabled).isEmpty()) {
            final CountDownLatch latch = new CountDownLatch(1);
            final Ref.ObjectRef fresh2 = new Ref.ObjectRef();
            LocationListener locationListener = new LocationListener() { // from class: com.candy.assistant.LocationTools$currentLocation$listener$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.location.LocationListener
                public void onLocationChanged(Location l) {
                    Intrinsics.checkNotNullParameter(l, "l");
                    fresh2.element = l;
                    latch.countDown();
                }

                @Override // android.location.LocationListener
                public void onProviderEnabled(String provider) {
                    Intrinsics.checkNotNullParameter(provider, "provider");
                }

                @Override // android.location.LocationListener
                public void onProviderDisabled(String provider) {
                    Intrinsics.checkNotNullParameter(provider, "provider");
                }

                @Override // android.location.LocationListener
                public void onStatusChanged(String provider, int status, Bundle extras) {
                }
            };
            try {
                Iterable $this$forEach$iv = enabled;
                for (Object element$iv : $this$forEach$iv) {
                    try {
                        String it5 = (String) element$iv;
                        fresh = fresh2;
                        CountDownLatch latch2 = latch;
                        try {
                            lm.requestLocationUpdates(it5, 0L, 0.0f, locationListener, Looper.getMainLooper());
                        } catch (Exception e3) {
                            try {
                                lm.removeUpdates(locationListener);
                            } catch (Exception e4) {
                            }
                            it = (Location) fresh.element;
                            if (it != null) {
                                return it;
                            }
                            if (it3 != null) {
                                if (now - it3.getTime() < ConfirmationGate.TRUST_WINDOW_MS) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    return it3;
                                }
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            try {
                                lm.removeUpdates(locationListener);
                                throw th;
                            } catch (Exception e5) {
                                throw th;
                            }
                        }
                    } catch (Exception e6) {
                        fresh = fresh2;
                        lm.removeUpdates(locationListener);
                        it = (Location) fresh.element;
                        if (it != null) {
                            return it;
                        }
                        if (it3 != null) {
                            if (now - it3.getTime() < ConfirmationGate.TRUST_WINDOW_MS) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                return it3;
                            }
                        }
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        lm.removeUpdates(locationListener);
                        throw th;
                    }
                }
                fresh = fresh2;
                try {
                    latch.await(timeoutMs, TimeUnit.MILLISECONDS);
                    try {
                        lm.removeUpdates(locationListener);
                    } catch (Exception e7) {
                    }
                } catch (Exception e8) {
                    lm.removeUpdates(locationListener);
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    lm.removeUpdates(locationListener);
                    throw th;
                }
            } catch (Exception e9) {
                fresh = fresh2;
            } catch (Throwable th5) {
                th = th5;
            }
            it = (Location) fresh.element;
            if (it != null) {
                return it;
            }
        }
        if (it3 != null) {
            if (now - it3.getTime() < ConfirmationGate.TRUST_WINDOW_MS) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return it3;
            }
        }
        return null;
    }

    private final String address(Location l) {
        Address a;
        try {
            if (!Geocoder.isPresent()) {
                return null;
            }
            try {
                List<Address> fromLocation = new Geocoder(this.app, Locale.getDefault()).getFromLocation(l.getLatitude(), l.getLongitude(), 1);
                if (fromLocation == null || (a = (Address) CollectionsKt.firstOrNull((List) fromLocation)) == null) {
                    return null;
                }
                Iterable $this$mapNotNull$iv = new IntRange(0, a.getMaxAddressLineIndex());
                Collection destination$iv$iv = new ArrayList();
                Iterator<Integer> it = $this$mapNotNull$iv.iterator();
                while (it.hasNext()) {
                    int element$iv$iv$iv = ((IntIterator) it).nextInt();
                    String addressLine = a.getAddressLine(element$iv$iv$iv);
                    if (addressLine != null) {
                        destination$iv$iv.add(addressLine);
                    }
                }
                String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv, ", ", null, null, 0, null, null, 62, null);
                if (StringsKt.isBlank(strJoinToString$default)) {
                    strJoinToString$default = null;
                }
                return strJoinToString$default;
            } catch (Exception e) {
                return null;
            }
        } catch (Exception e2) {
            return null;
        }
    }

    private final String link(Location l) {
        String str = String.format(Locale.US, "%.6f", Arrays.copyOf(new Object[]{Double.valueOf(l.getLatitude())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format(Locale.US, "%.6f", Arrays.copyOf(new Object[]{Double.valueOf(l.getLongitude())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return "https://maps.google.com/?q=" + str + "," + str2;
    }

    private final String locationText(Location l, String intro) {
        String a = address(l);
        StringBuilder $this$locationText_u24lambda_u2413 = new StringBuilder();
        if (!StringsKt.isBlank(intro)) {
            $this$locationText_u24lambda_u2413.append(StringsKt.trim((CharSequence) intro).toString()).append('\n');
        }
        $this$locationText_u24lambda_u2413.append("📍 ");
        if (a != null) {
            $this$locationText_u24lambda_u2413.append(a).append('\n');
        }
        $this$locationText_u24lambda_u2413.append(link(l));
        String string = $this$locationText_u24lambda_u2413.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final ActionResult myLocation() {
        ActionResult it = ensurePermission();
        if (it != null) {
            return it;
        }
        Location l = currentLocation$default(this, 0L, 1, null);
        if (l == null) {
            return fail("Location nahi mili. Phone ka Location (GPS) ON karke dobara try karo.");
        }
        String a = address(l);
        String str = a == null ? "address nahi mila" : a;
        String str2 = String.format(Locale.US, "%.5f", Arrays.copyOf(new Object[]{Double.valueOf(l.getLatitude())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String str3 = String.format(Locale.US, "%.5f", Arrays.copyOf(new Object[]{Double.valueOf(l.getLongitude())}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return ok("Abhi user yahan hai: " + str + " (lat " + str2 + ", lng " + str3 + "), accuracy ~" + ((int) l.getAccuracy()) + " m. Maps link: " + link(l));
    }

    private final SharedPreferences placesPrefs() {
        return this.app.getSharedPreferences("mira_places", 0);
    }

    private final ActionResult savePlace(String nameRaw, String addressRaw) {
        String value;
        String name = StringsKt.trim((CharSequence) nameRaw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(name, "toLowerCase(...)");
        if (name.length() == 0) {
            return fail("Place ka naam chahiye (jaise home, office)");
        }
        if (StringsKt.isBlank(addressRaw)) {
            ActionResult it = ensurePermission();
            if (it != null) {
                return it;
            }
            Location l = currentLocation$default(this, 0L, 1, null);
            if (l == null) {
                return fail("Abhi ki location nahi mili, GPS ON karo.");
            }
            value = l.getLatitude() + "," + l.getLongitude();
        } else {
            value = StringsKt.trim((CharSequence) addressRaw).toString();
        }
        placesPrefs().edit().putString(name, value).apply();
        return ok("'" + name + "' save ho gaya. Ab bolo '" + name + " jana hai' to navigation shuru ho jayegi.");
    }

    private final String savedPlace(String name) {
        SharedPreferences sharedPreferencesPlacesPrefs = placesPrefs();
        String lowerCase = StringsKt.trim((CharSequence) name).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return sharedPreferencesPlacesPrefs.getString(lowerCase, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00be  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    private final ActionResult navigate(String placeRaw, String modeRaw, boolean avoidTolls) {
        String mode;
        String place = StringsKt.trim((CharSequence) placeRaw).toString();
        if (place.length() == 0) {
            return fail("Kahan jana hai? Destination ka naam chahiye");
        }
        String target = savedPlace(place);
        if (target == null) {
            target = place;
        }
        String lowerCase = StringsKt.trim((CharSequence) modeRaw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "bicycling":
                mode = "b";
                break;
            case "transit":
                mode = "r";
                break;
            case "paidal":
                mode = "w";
                break;
            case "two-wheeler":
                mode = "l";
                break;
            case "bicycle":
                mode = "b";
                break;
            case "bus":
                mode = "r";
                break;
            case "bike":
                mode = "b";
                break;
            case "walk":
                mode = "w";
                break;
            case "cycle":
                mode = "b";
                break;
            case "train":
                mode = "r";
                break;
            case "motorcycle":
            case "two_wheeler":
                mode = "l";
                break;
            case "walking":
                mode = "w";
                break;
            case "bike_motor":
            case "scooter":
                mode = "l";
                break;
            default:
                mode = "d";
                break;
        }
        StringBuilder q = new StringBuilder("google.navigation:q=").append(Uri.encode(target)).append("&mode=").append(mode);
        if (avoidTolls) {
            q.append("&avoid=t");
        }
        Intent i = new Intent("android.intent.action.VIEW", Uri.parse(q.toString())).setPackage("com.google.android.apps.maps");
        Intrinsics.checkNotNullExpressionValue(i, "setPackage(...)");
        if (this.ex.launch$app_debug(i)) {
            return ok("Google Maps me '" + place + "' tak ka live route shuru kar diya (yahan se). Mode: " + modeLabel(mode) + ".");
        }
        Intent fallback = new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/maps/dir/?api=1&destination=" + Uri.encode(target) + "&travelmode=" + travelMode(mode)));
        return this.ex.launch$app_debug(fallback) ? ok("Map me '" + place + "' ka route khol diya.") : fail("Maps khul nahi paya");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0038 A[ORIG_RETURN, RETURN] */
    private final String modeLabel(String m) {
        switch (m) {
            case "b":
                return "cycle";
            case "l":
                return "two-wheeler";
            case "r":
                return "transit";
            case "w":
                return "paidal";
            default:
                return "car";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0032 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0035 A[ORIG_RETURN, RETURN] */
    private final String travelMode(String m) {
        switch (m) {
            case "b":
            case "l":
                return "bicycling";
            case "r":
                return "transit";
            case "w":
                return "walking";
            default:
                return "driving";
        }
    }

    private final ActionResult nearby(String categoryRaw) {
        String c = StringsKt.trim((CharSequence) categoryRaw).toString();
        if (c.length() == 0) {
            return fail("Kya dhoondhna hai? (petrol pump, hospital, ATM ...)");
        }
        Intent i = new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(c + " near me"))).setPackage("com.google.android.apps.maps");
        Intrinsics.checkNotNullExpressionValue(i, "setPackage(...)");
        if (this.ex.launch$app_debug(i)) {
            return ok("Maps me paas ke '" + c + "' dikha diye.");
        }
        return this.ex.launch$app_debug(new Intent("android.intent.action.VIEW", Uri.parse(new StringBuilder().append("geo:0,0?q=").append(Uri.encode(new StringBuilder().append(c).append(" near me").toString())).toString()))) ? ok("Map me '" + c + "' khol diya.") : fail("Maps khul nahi paya");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4 A[Catch: Exception -> 0x01be, TRY_ENTER, TryCatch #0 {Exception -> 0x01be, blocks: (B:21:0x0047, B:30:0x0079, B:35:0x0091, B:42:0x00b4, B:44:0x00c5, B:47:0x00d3), top: B:64:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5 A[Catch: Exception -> 0x01be, TryCatch #0 {Exception -> 0x01be, blocks: (B:21:0x0047, B:30:0x0079, B:35:0x0091, B:42:0x00b4, B:44:0x00c5, B:47:0x00d3), top: B:64:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0148  */
    /* JADX WARN: Code duplicated, block: B:52:0x015c  */
    /* JADX WARN: Code duplicated, block: B:55:0x019c A[ADDED_TO_REGION, REMOVE] */
    private final ActionResult distanceTo(String placeRaw) {
        Double lat;
        String str;
        List<Address> fromLocationName;
        Address a;
        Location $this$distanceTo_u24lambda_u2417;
        int h;
        String str2;
        String string;
        String place = StringsKt.trim((CharSequence) placeRaw).toString();
        if (place.length() == 0) {
            return fail("Kis jagah tak ki doori? Naam chahiye");
        }
        ActionResult it = ensurePermission();
        if (it == null) {
            Double lng = null;
            Location here = currentLocation$default(this, 0L, 1, null);
            if (here == null) {
                return fail("Abhi ki location nahi mili, GPS ON karo.");
            }
            String target = savedPlace(place);
            if (target == null) {
                target = place;
            }
            try {
                List parts = StringsKt.split$default((CharSequence) target, new char[]{','}, false, 0, 6, (Object) null);
                String str3 = (String) CollectionsKt.getOrNull(parts, 0);
                if (str3 == null) {
                    lat = null;
                    str = (String) CollectionsKt.getOrNull(parts, 1);
                    if (str != null) {
                        lng = StringsKt.toDoubleOrNull(string);
                    }
                    if (parts.size() != 2) {
                        fromLocationName = new Geocoder(this.app, Locale.getDefault()).getFromLocationName(target, 1);
                        if (fromLocationName != null) {
                        }
                        return fail("'" + place + "' map par nahi mila");
                    }
                    fromLocationName = new Geocoder(this.app, Locale.getDefault()).getFromLocationName(target, 1);
                    if (fromLocationName != null) {
                    }
                    return fail("'" + place + "' map par nahi mila");
                    Location dest = $this$distanceTo_u24lambda_u2417;
                    double km = ((double) here.distanceTo(dest)) / 1000.0d;
                    double road = 1.3d * km;
                    double hours = road / 45.0d;
                    h = (int) hours;
                    int m = (int) ((hours - ((double) h)) * ((double) 60));
                    String str4 = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(km)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    String str5 = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(road)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    if (h > 0) {
                        str2 = h + " ghante ";
                    } else {
                        str2 = "";
                    }
                    return ok("'" + place + "' yahan se seedhi line me lagbhag " + str4 + " km hai; sadak se ~" + str5 + " km (andaza), car se karib " + str2 + m + " minute. Exact route ke liye navigate_to use karo.");
                }
                try {
                    String string2 = StringsKt.trim((CharSequence) str3).toString();
                    if (string2 != null) {
                        lat = StringsKt.toDoubleOrNull(string2);
                    } else {
                        lat = null;
                    }
                    str = (String) CollectionsKt.getOrNull(parts, 1);
                    if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
                        lng = StringsKt.toDoubleOrNull(string);
                    }
                    if (parts.size() != 2 && lat != null && lng != null) {
                        $this$distanceTo_u24lambda_u2417 = new Location("saved");
                        $this$distanceTo_u24lambda_u2417.setLatitude(lat.doubleValue());
                        $this$distanceTo_u24lambda_u2417.setLongitude(lng.doubleValue());
                    } else {
                        fromLocationName = new Geocoder(this.app, Locale.getDefault()).getFromLocationName(target, 1);
                        if (fromLocationName != null || (a = (Address) CollectionsKt.firstOrNull((List) fromLocationName)) == null) {
                            try {
                                return fail("'" + place + "' map par nahi mila");
                            } catch (Exception e) {
                            }
                        } else {
                            Location $this$distanceTo_u24lambda_u2418 = new Location("geo");
                            $this$distanceTo_u24lambda_u2418.setLatitude(a.getLatitude());
                            $this$distanceTo_u24lambda_u2418.setLongitude(a.getLongitude());
                            $this$distanceTo_u24lambda_u2417 = $this$distanceTo_u24lambda_u2418;
                        }
                    }
                    Location dest2 = $this$distanceTo_u24lambda_u2417;
                    double km2 = ((double) here.distanceTo(dest2)) / 1000.0d;
                    double road2 = 1.3d * km2;
                    double hours2 = road2 / 45.0d;
                    h = (int) hours2;
                    int m2 = (int) ((hours2 - ((double) h)) * ((double) 60));
                    String str6 = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(km2)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    String str7 = String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(road2)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                    if (h > 0) {
                        str2 = h + " ghante ";
                    } else {
                        str2 = "";
                    }
                    return ok("'" + place + "' yahan se seedhi line me lagbhag " + str6 + " km hai; sadak se ~" + str7 + " km (andaza), car se karib " + str2 + m2 + " minute. Exact route ke liye navigate_to use karo.");
                } catch (Exception e2) {
                }
            } catch (Exception e3) {
            }
            return fail("'" + place + "' ki jagah dhoondh nahi paya (internet check karo)");
        }
        return it;
    }

    private final String appKind(String raw) {
        String a = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(a, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) a, (CharSequence) "business", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) a, (CharSequence) "w4b", false, 2, (Object) null)) {
            return "wa_business";
        }
        return (StringsKt.contains$default((CharSequence) a, (CharSequence) "messenger", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) a, (CharSequence) "facebook", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) a, (CharSequence) "fb", false, 2, (Object) null)) ? "messenger" : "whatsapp";
    }

    private final ActionResult sendLocationMessage(String appRaw, String contact, String message) {
        if (StringsKt.isBlank(contact)) {
            return fail("Kisko bhejna hai? Contact ka naam chahiye");
        }
        ActionResult it = ensurePermission();
        if (it != null) {
            return it;
        }
        Location l = currentLocation$default(this, 0L, 1, null);
        if (l == null) {
            return fail("Location nahi mili. Phone ka Location (GPS) ON karke dobara try karo.");
        }
        String text = locationText(l, message);
        if (Intrinsics.areEqual(appKind(appRaw), "messenger")) {
            Intent i = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", text).setPackage(ImageTools.MESSENGER_PKG);
            Intrinsics.checkNotNullExpressionValue(i, "setPackage(...)");
            return this.ex.launch$app_debug(i) ? ok("Messenger me location ka link khul gaya; contact '" + contact + "' user ko khud chunna hoga aur Send dabana hoga.") : fail("Messenger khul nahi paya");
        }
        return this.ex.sendWhatsApp$app_debug(contact, text, Intrinsics.areEqual(appKind(appRaw), "wa_business"));
    }

    private final ActionResult sendLiveLocation(String appRaw, String contact, int minutesRaw) throws InterruptedException, IOException {
        if (StringsKt.isBlank(contact)) {
            return fail("Kisko live location bhejni hai? Contact ka naam chahiye");
        }
        ActionResult it = ensurePermission();
        if (it != null) {
            return it;
        }
        int minutes = minutesRaw <= 0 ? 60 : minutesRaw;
        CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.getInstance();
        if (svc == null) {
            return this.ex.needAccessibility$app_debug();
        }
        String kind = appKind(appRaw);
        if (Intrinsics.areEqual(kind, "messenger")) {
            return messengerLive(svc, contact);
        }
        Object chat = this.ex.openWhatsAppChat$app_debug(contact, "", Intrinsics.areEqual(kind, "wa_business"));
        if (chat instanceof ActionResult) {
            return (ActionResult) chat;
        }
        Intrinsics.checkNotNull(chat, "null cannot be cast to non-null type com.candy.assistant.ActionExecutor.ChatOpen");
        if (!svc.waitForPackage(((ActionExecutor.ChatOpen) chat).getPkg(), 9000L)) {
            return fail("WhatsApp screen par nahi aaya");
        }
        Thread.sleep(900L);
        return whatsappLive(svc, ((ActionExecutor.ChatOpen) chat).getPkg(), ((ActionExecutor.ChatOpen) chat).getWho(), minutes);
    }

    static /* synthetic */ boolean clickText$default(LocationTools locationTools, CandyAccessibilityService candyAccessibilityService, String str, String[] strArr, long j, int i, Object obj) {
        if ((i & 8) != 0) {
            j = AssistantStateMachine.STOP_TIMEOUT_MS;
        }
        return locationTools.clickText(candyAccessibilityService, str, strArr, j);
    }

    private final boolean clickText(CandyAccessibilityService svc, String pkg, String[] labels, long wait) throws InterruptedException {
        long end = System.currentTimeMillis() + wait;
        while (true) {
            if (System.currentTimeMillis() >= end) {
                return false;
            }
            for (String l : labels) {
                AccessibilityNodeInfo n = svc.findByText(l, pkg);
                if (n != null && svc.click(n)) {
                    return true;
                }
            }
            Thread.sleep(250L);
        }
    }

    private final boolean permissionDialogOpen(CandyAccessibilityService svc) {
        String strCurrentPackage = svc.currentPackage();
        return strCurrentPackage != null && StringsKt.contains$default((CharSequence) strCurrentPackage, (CharSequence) "permissioncontroller", false, 2, (Object) null);
    }

    private final ActionResult whatsappLive(final CandyAccessibilityService svc, final String pkg, String who, int minutes) throws InterruptedException {
        String str;
        AccessibilityNodeInfo attach = svc.waitFor(9000L, new Function0() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocationTools.whatsappLive$lambda$21(svc, pkg);
            }
        });
        if (attach == null) {
            return fail("WhatsApp me Attach (pin) button nahi mila");
        }
        if (!svc.click(attach)) {
            return fail("Attach button dab nahi paya");
        }
        if (!clickText(svc, pkg, new String[]{"Location"}, 5000L)) {
            return fail("Attach menu me 'Location' nahi mila");
        }
        if (permissionDialogOpen(svc)) {
            return fail("Android location permission maang raha hai. User 'While using the app' / Allow dabaye, phir command dobara bole.");
        }
        if (!clickText(svc, pkg, new String[]{"Share live location"}, 9000L)) {
            return fail("'Share live location' option nahi mila. WhatsApp ko Location permission (Allow all the time / While using) dena padega.");
        }
        clickText(svc, pkg, new String[]{"Continue"}, 2200L);
        if (permissionDialogOpen(svc)) {
            return fail("Android location permission maang raha hai. User Allow dabaye, phir command dobara bole.");
        }
        if (minutes <= 15) {
            str = "15 minutes";
        } else {
            str = minutes <= 60 ? "1 hour" : "8 hours";
        }
        String label = str;
        clickText(svc, pkg, new String[]{label}, AssistantStateMachine.QUIET_MS);
        AccessibilityNodeInfo send = svc.waitFor(6000L, new Function0() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocationTools.whatsappLive$lambda$22(svc, pkg);
            }
        });
        if (send == null) {
            return fail("Live location ka Send button nahi mila");
        }
        if (!svc.click(send)) {
            return fail("Send button dab nahi paya");
        }
        AccessibilityNodeInfo shared = svc.waitFor(7000L, new Function0() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocationTools.whatsappLive$lambda$23(svc, pkg);
            }
        });
        return shared != null ? ok("'" + who + "' ko " + label + " ke liye live location bhej di.") : ok("'" + who + "' ko live location bhejne ke liye Send dabaya; confirm nahi ho paya, user chat me ek baar check kar le.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityNodeInfo whatsappLive$lambda$21(CandyAccessibilityService $svc, String $pkg) {
        AccessibilityNodeInfo accessibilityNodeInfoFindById = $svc.findById($pkg + ":id/input_attach_button", $pkg);
        if (accessibilityNodeInfoFindById != null) {
            return accessibilityNodeInfoFindById;
        }
        AccessibilityNodeInfo accessibilityNodeInfoFindById2 = $svc.findById($pkg + ":id/attach_button", $pkg);
        return accessibilityNodeInfoFindById2 == null ? $svc.findByText("Attach", $pkg) : accessibilityNodeInfoFindById2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityNodeInfo whatsappLive$lambda$22(CandyAccessibilityService $svc, String $pkg) {
        AccessibilityNodeInfo accessibilityNodeInfoFindById = $svc.findById($pkg + ":id/send", $pkg);
        return accessibilityNodeInfoFindById == null ? $svc.findByText("Send", $pkg) : accessibilityNodeInfoFindById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityNodeInfo whatsappLive$lambda$23(CandyAccessibilityService $svc, String $pkg) {
        AccessibilityNodeInfo accessibilityNodeInfoFindByText = $svc.findByText("Stop sharing", $pkg);
        return accessibilityNodeInfoFindByText == null ? $svc.findByText("Live location", $pkg) : accessibilityNodeInfoFindByText;
    }

    private final ActionResult messengerLive(final CandyAccessibilityService svc, final String contact) throws InterruptedException {
        final String pkg = ImageTools.MESSENGER_PKG;
        Intent launch = this.app.getPackageManager().getLaunchIntentForPackage(ImageTools.MESSENGER_PKG);
        if (launch == null) {
            return fail("Messenger is phone me install nahi hai");
        }
        if (!this.ex.launch$app_debug(launch)) {
            return fail("Messenger khul nahi paya");
        }
        if (!svc.waitForPackage(ImageTools.MESSENGER_PKG, 9000L)) {
            return fail("Messenger screen par nahi aaya");
        }
        Thread.sleep(800L);
        if (!clickText(svc, ImageTools.MESSENGER_PKG, new String[]{"Search"}, 5000L)) {
            return fail("Messenger me Search nahi mila");
        }
        AccessibilityNodeInfo box = svc.waitFor(AssistantStateMachine.STOP_TIMEOUT_MS, new Function0() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return svc.findEditable(pkg);
            }
        });
        if (box == null) {
            return fail("Messenger search box nahi mila");
        }
        svc.setText(box, contact);
        Thread.sleep(AssistantStateMachine.QUIET_SLEEP_MS);
        AccessibilityNodeInfo hit = svc.waitFor(5000L, new Function0() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocationTools.messengerLive$lambda$26(svc, pkg, contact);
            }
        });
        if (hit == null) {
            return fail("Messenger me '" + contact + "' nahi mila");
        }
        if (!svc.click(hit)) {
            return fail("Messenger chat khul nahi payi");
        }
        Thread.sleep(1200L);
        if (!clickText(svc, ImageTools.MESSENGER_PKG, new String[]{"More", "Open more actions", "Open more"}, 5000L)) {
            return fail("Messenger ka '+' menu nahi mila");
        }
        if (!clickText(svc, ImageTools.MESSENGER_PKG, new String[]{"Location"}, AssistantStateMachine.STOP_TIMEOUT_MS)) {
            return fail("Messenger me 'Location' nahi mila");
        }
        if (permissionDialogOpen(svc)) {
            return fail("Android location permission maang raha hai. User Allow dabaye, phir command dobara bole.");
        }
        if (!clickText(svc, ImageTools.MESSENGER_PKG, new String[]{"Share live location", "Live location", "Start sharing"}, 6000L)) {
            return fail("Messenger me 'live location' option nahi mila (is version me alag ho sakta hai).");
        }
        clickText(svc, ImageTools.MESSENGER_PKG, new String[]{"Start sharing", "Share", "Send"}, AssistantStateMachine.QUIET_MS);
        return ok("Messenger me '" + contact + "' ke liye live location share karne ke steps chala diye; user chat me ek baar check kar le.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityNodeInfo messengerLive$lambda$26(CandyAccessibilityService $svc, String $pkg, final String $contact) {
        return (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) $svc.findNodes($pkg, new Function1() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LocationTools.messengerLive$lambda$26$lambda$25($contact, (AccessibilityNodeInfo) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean messengerLive$lambda$26$lambda$25(String $contact, AccessibilityNodeInfo n) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(n, "n");
        CharSequence text = n.getText();
        if ((text == null || (string2 = text.toString()) == null || !StringsKt.contains((CharSequence) string2, (CharSequence) $contact, true)) ? false : true) {
            CharSequence className = n.getClassName();
            if (!((className == null || (string = className.toString()) == null || !StringsKt.contains$default((CharSequence) string, (CharSequence) "EditText", false, 2, (Object) null)) ? false : true)) {
                return true;
            }
        }
        return false;
    }

    private final ActionResult stopLiveLocation(String appRaw, String contact) throws InterruptedException, IOException {
        if (StringsKt.isBlank(contact)) {
            return fail("Kiske chat me live location band karni hai? Contact ka naam chahiye");
        }
        CandyAccessibilityService svc = CandyAccessibilityService.INSTANCE.getInstance();
        if (svc == null) {
            return this.ex.needAccessibility$app_debug();
        }
        String kind = appKind(appRaw);
        if (Intrinsics.areEqual(kind, "messenger")) {
            return fail("Messenger me live location band karne ke liye chat khol kar 'Stop sharing' khud dabana hoga.");
        }
        Object chat = this.ex.openWhatsAppChat$app_debug(contact, "", Intrinsics.areEqual(kind, "wa_business"));
        if (chat instanceof ActionResult) {
            return (ActionResult) chat;
        }
        Intrinsics.checkNotNull(chat, "null cannot be cast to non-null type com.candy.assistant.ActionExecutor.ChatOpen");
        if (!svc.waitForPackage(((ActionExecutor.ChatOpen) chat).getPkg(), 9000L)) {
            return fail("WhatsApp screen par nahi aaya");
        }
        Thread.sleep(900L);
        if (!clickText(svc, ((ActionExecutor.ChatOpen) chat).getPkg(), new String[]{"Stop sharing"}, 6000L)) {
            return fail("'" + ((ActionExecutor.ChatOpen) chat).getWho() + "' ke chat me chalti hui live location nahi mili");
        }
        clickText(svc, ((ActionExecutor.ChatOpen) chat).getPkg(), new String[]{"Stop"}, AssistantStateMachine.QUIET_MS);
        return ok("'" + ((ActionExecutor.ChatOpen) chat).getWho() + "' ke liye live location sharing band kar di.");
    }

    private final SharedPreferences emergencyPrefs() {
        return this.app.getSharedPreferences("mira_places", 0);
    }

    private final ActionResult setEmergency(String namesRaw) {
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) namesRaw, new char[]{',', Typography.amp}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (!StringsKt.isBlank(it2)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List names = CollectionsKt.take((List) destination$iv$iv2, 3);
        if (names.isEmpty()) {
            return fail("Emergency contact ka naam chahiye (max 3)");
        }
        emergencyPrefs().edit().putString("__emergency__", CollectionsKt.joinToString$default(names, "|", null, null, 0, null, null, 62, null)).apply();
        return ok("Emergency contacts save ho gaye: " + CollectionsKt.joinToString$default(names, ", ", null, null, 0, null, null, 62, null) + ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActionResult sendEmergency() {
        String string = emergencyPrefs().getString("__emergency__", "");
        if (string == null) {
            string = "";
        }
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) string, new char[]{'|'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!StringsKt.isBlank((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List names = (List) destination$iv$iv;
        if (names.isEmpty()) {
            return fail("Emergency contact set nahi hai. Pehle bolo: 'emergency contact Papa set karo'.");
        }
        ActionResult it = ensurePermission();
        if (it != null) {
            return it;
        }
        Location l = currentLocation$default(this, 0L, 1, null);
        if (l == null) {
            return fail("Location nahi mili. GPS ON karo.");
        }
        String text = locationText(l, "🆘 Emergency! Mujhe madad chahiye. Meri abhi ki location:");
        List $this$map$iv = names;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String n = (String) item$iv$iv;
            destination$iv$iv2.add(TuplesKt.to(n, ActionExecutor.sendWhatsApp$app_debug$default(this.ex, n, text, false, 4, null)));
        }
        Iterable results = (List) destination$iv$iv2;
        Iterable $this$filter$iv2 = results;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            if (((ActionResult) ((Pair) element$iv$iv2).getSecond()).getOk()) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            destination$iv$iv4.add((String) ((Pair) item$iv$iv2).getFirst());
        }
        List okNames = (List) destination$iv$iv4;
        Iterable $this$filter$iv3 = results;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv3) {
            if (!((ActionResult) ((Pair) element$iv$iv3).getSecond()).getOk()) {
                destination$iv$iv5.add(element$iv$iv3);
            }
        }
        List bad = (List) destination$iv$iv5;
        if (okNames.isEmpty()) {
            return fail("Emergency location kisi ko nahi ja payi: " + ((ActionResult) ((Pair) CollectionsKt.first(bad)).getSecond()).getMessage());
        }
        return ok("Emergency location " + CollectionsKt.joinToString$default(okNames, ", ", null, null, 0, null, null, 62, null) + " ko bhej di." + (bad.isEmpty() ? "" : " " + CollectionsKt.joinToString$default(bad, ", ", null, null, 0, null, new Function1() { // from class: com.candy.assistant.LocationTools$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LocationTools.sendEmergency$lambda$35((Pair) obj);
            }
        }, 30, null) + " ko nahi ja payi: " + ((ActionResult) ((Pair) CollectionsKt.first(bad)).getSecond()).getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sendEmergency$lambda$35(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (CharSequence) it.getFirst();
    }

    /* JADX INFO: compiled from: LocationTools.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\n \u000b*\u0004\u0018\u00010\n0\n2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\rJ4\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0019\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/candy/assistant/LocationTools$Companion;", "", "<init>", "()V", "NAMES", "", "", "getNAMES", "()Ljava/util/Set;", "str", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "int", "fn", "name", "desc", "props", "required", "", "declarations", "", "arr", "Lorg/json/JSONArray;", "PROMPT", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getNAMES() {
            return LocationTools.NAMES;
        }

        private final JSONObject str(String d) {
            return new JSONObject().put("type", "STRING").put("description", d);
        }

        /* JADX INFO: renamed from: int, reason: not valid java name */
        private final JSONObject m159int(String d) {
            return new JSONObject().put("type", "INTEGER").put("description", d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ JSONObject fn$default(Companion companion, String str, String str2, JSONObject jSONObject, List list, int i, Object obj) {
            if ((i & 4) != 0) {
                jSONObject = null;
            }
            if ((i & 8) != 0) {
                list = CollectionsKt.emptyList();
            }
            return companion.fn(str, str2, jSONObject, list);
        }

        private final JSONObject fn(String name, String desc, JSONObject props, List<String> required) throws JSONException {
            JSONObject o = new JSONObject().put("name", name).put("description", desc);
            if (props != null) {
                o.put("parameters", new JSONObject().put("type", "OBJECT").put("properties", props).put("required", new JSONArray((Collection) required)));
            }
            Intrinsics.checkNotNull(o);
            return o;
        }

        public final void declarations(JSONArray arr) {
            Intrinsics.checkNotNullParameter(arr, "arr");
            JSONObject appDesc = str("whatsapp (default), whatsapp business, or messenger");
            arr.put(fn("send_live_location", "Share the user's LIVE location (real-time, moving) with a contact in WhatsApp, WhatsApp Business or Messenger, exactly like Attach > Location > Share live location. Use for 'Ajit ko mera live location bhejo'. Needs Accessibility ON. If the app is not named use whatsapp. If duration is not said use 60.", new JSONObject().put(AssistantState.OWNER_APP, appDesc).put("contact_name", str("Saved contact name as the user said it")).put("duration_minutes", m159int("15, 60 or 480 (15 min / 1 hour / 8 hours)")), CollectionsKt.listOf("contact_name")));
            arr.put(fn("stop_live_location", "Stop sharing live location with a contact in WhatsApp / WhatsApp Business ('live location band karo').", new JSONObject().put(AssistantState.OWNER_APP, appDesc).put("contact_name", str("Contact name")), CollectionsKt.listOf("contact_name")));
            arr.put(fn("send_location_message", "Send the user's CURRENT (one-time, not live) location as a Google Maps link text to a contact. Use when the user says 'meri location bhej do' without saying live.", new JSONObject().put(AssistantState.OWNER_APP, appDesc).put("contact_name", str("Contact name")).put("message", str("Optional text before the link, e.g. 'Main yahan hoon'")), CollectionsKt.listOf("contact_name")));
            arr.put(fn$default(this, "get_my_location", "Tell where the user is right now (address + coordinates). Use for 'main kahan hoon', 'meri location kya hai'.", null, null, 12, null));
            arr.put(fn("distance_to", "Approximate distance and travel time from the user's current location to a place.", new JSONObject().put("place", str("Place name or saved place")), CollectionsKt.listOf("place")));
            arr.put(fn("nearby_search", "Show places near the user on Google Maps, e.g. petrol pump, hospital, ATM, restaurant, pharmacy.", new JSONObject().put("category", str("What to find nearby")), CollectionsKt.listOf("category")));
            arr.put(fn("save_place", "Save a named place (home, office, mandir ...). With no address it saves the user's current location.", new JSONObject().put("name", str("Short name such as home or office")).put("address", str("Optional address; leave empty to use the current location")), CollectionsKt.listOf("name")));
            arr.put(fn("set_emergency_contact", "Save up to 3 emergency contact names (saved contacts) for send_emergency_location.", new JSONObject().put("contact_names", str("Comma separated contact names")), CollectionsKt.listOf("contact_names")));
            arr.put(fn$default(this, "send_emergency_location", "SOS: WhatsApp the user's current location with an emergency message to the saved emergency contacts. Only when the user clearly asks for emergency / SOS / madad.", null, null, 12, null));
        }
    }
}
