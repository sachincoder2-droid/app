package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Rq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1833Rq extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1833Rq(int i, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        boolean z;
        boolean z2;
        int i;
        Object nu2;
        boolean z3 = false;
        switch (this.P) {
            case 0:
                Context context = this.Q;
                try {
                    context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)).addFlags(268435456));
                    break;
                } catch (Throwable unused) {
                }
                this.R.setValue(Boolean.FALSE);
                return UG2.a;
            case 1:
                GD0 gd0 = MayaForegroundService.T5;
                Context context2 = this.Q;
                GD0.G(context2, new Intent(context2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.VOICE_REPLY_SEND"));
                this.R.setValue(Boolean.FALSE);
                return UG2.a;
            case 2:
                GD0 gd1 = MayaForegroundService.T5;
                Context context3 = this.Q;
                GD0.G(context3, new Intent(context3, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.VOICE_REPLY_CANCEL"));
                this.R.setValue(Boolean.FALSE);
                return UG2.a;
            case 3:
                Context context4 = this.Q;
                context4.getSharedPreferences("maya_code_export", 0).edit().remove("export_tree_uri").apply();
                this.R.setValue(Ch3.b(context4));
                return UG2.a;
            case 4:
                this.Q.getSharedPreferences("maya_faces", 0).edit().putLong("consent_v1", System.currentTimeMillis()).apply();
                this.R.setValue(Boolean.TRUE);
                return UG2.a;
            case 5:
                this.R.setValue(Boolean.FALSE);
                C2363Ws1.a.d(this.Q);
                return UG2.a;
            case 6:
                this.R.setValue(Boolean.FALSE);
                C2363Ws1 c2363Ws1 = C2363Ws1.a;
                Context context5 = this.Q;
                synchronized (c2363Ws1) {
                    try {
                        C2020Tk2 c2020Tk2 = C2363Ws1.h;
                        if ((c2020Tk2 == null || !c2020Tk2.c()) && C2363Ws1.j == null) {
                            Context applicationContext = context5.getApplicationContext();
                            C2544Yl2 c2544Yl2 = C2363Ws1.e;
                            InterfaceC1635Ps1 interfaceC1635Ps1 = (InterfaceC1635Ps1) c2544Yl2.getValue();
                            long jT = C2363Ws1.t(interfaceC1635Ps1);
                            Object systemService = applicationContext.getSystemService("connectivity");
                            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                            C8747wZ c8747wZ = new C8747wZ(applicationContext, 3);
                            try {
                                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addCapability(11).build();
                                C2363Ws1.j = c8747wZ;
                                C2363Ws1.k = connectivityManager;
                                C2363Ws1.l = applicationContext;
                                C2363Ws1.m = interfaceC1635Ps1;
                                C1531Os1 c1531Os1 = new C1531Os1(jT);
                                c2544Yl2.getClass();
                                c2544Yl2.j(null, c1531Os1);
                                if (connectivityManager == null) {
                                    throw new IllegalStateException("no connectivity service");
                                }
                                connectivityManager.registerNetworkCallback(networkRequestBuild, c8747wZ);
                                C2363Ws1.s("TTS-LOCAL pack " + C2363Ws1.b.a + ": waiting for an unmetered network");
                            } catch (Exception e) {
                                C2363Ws1.j = null;
                                C2363Ws1.k = null;
                                C2363Ws1.l = null;
                                C2544Yl2 c2544Yl3 = C2363Ws1.e;
                                C1219Ls1 c1219Ls1 = new C1219Ls1(jT, 1, "cannot watch the network: ".concat(e.getClass().getSimpleName()));
                                c2544Yl3.getClass();
                                c2544Yl3.j(null, c1219Ls1);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return UG2.a;
            case 7:
                Context context6 = this.Q;
                C2363Ws1 c2363Ws2 = C2363Ws1.a;
                try {
                    Object systemService2 = context6.getApplicationContext().getSystemService("connectivity");
                    ConnectivityManager connectivityManager2 = systemService2 instanceof ConnectivityManager ? (ConnectivityManager) systemService2 : null;
                    nu1 = Boolean.valueOf(connectivityManager2 != null ? connectivityManager2.isActiveNetworkMetered() : true);
                    break;
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                Object obj = Boolean.TRUE;
                if (nu1 instanceof NU1) {
                    nu1 = obj;
                }
                if (((Boolean) nu1).booleanValue()) {
                    this.R.setValue(obj);
                } else {
                    C2363Ws1.a.d(context6);
                }
                return UG2.a;
            case 8:
                InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                String string = AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString();
                if (string.length() > 0) {
                    GD0 gd2 = MayaForegroundService.T5;
                    GD0.E(this.Q, string.concat(" ka analysis karo"));
                    interfaceC6123mk1.setValue("");
                }
                return UG2.a;
            case 9:
                GD0 gd3 = MayaForegroundService.T5;
                Map map = AbstractC5257jX0.a;
                GD0.E(this.Q, AbstractC3708dj.j(AbstractC5868ln2.s0((String) this.R.getValue()).toString(), " ka SEO audit karo"));
                return UG2.a;
            case 10:
                GD0 gd4 = MayaForegroundService.T5;
                Map map2 = AbstractC5257jX0.a;
                GD0.E(this.Q, AbstractC1329Mu.h("in competitors ka research karo: ", AbstractC5868ln2.s0((String) this.R.getValue()).toString()));
                return UG2.a;
            case 11:
                try {
                    this.Q.getApplicationContext().getSharedPreferences("maya_first_run", 0).edit().putBoolean("intro_film_seen", true).apply();
                    break;
                } catch (Throwable unused2) {
                }
                this.R.setValue(Boolean.FALSE);
                return UG2.a;
            case 12:
                boolean zBooleanValue = ((Boolean) this.R.getValue()).booleanValue();
                C2544Yl2 c2544Yl4 = C9106xt1.a;
                Context context7 = this.Q;
                try {
                    z = context7.getApplicationContext().getSharedPreferences("maya_first_run", 0).getBoolean("welcome_setup_shown", false);
                    break;
                } catch (Exception unused3) {
                    z = false;
                }
                if (zBooleanValue) {
                    SharedPreferences sharedPreferences = context7.getApplicationContext().getSharedPreferences("maya_first_run", 0);
                    try {
                        z2 = sharedPreferences.getBoolean("intro_film_seen", false);
                    } catch (Exception unused4) {
                        z2 = true;
                    }
                    try {
                        i = sharedPreferences.getInt("intro_film_starts", 0);
                    } catch (Exception unused5) {
                        i = 2;
                    }
                    if (zBooleanValue && !z2 && !z && i < 2) {
                        try {
                            sharedPreferences.edit().putInt("intro_film_starts", i + 1).apply();
                            break;
                        } catch (Throwable unused6) {
                        }
                        z3 = true;
                    }
                    break;
                }
                return T03.h(Boolean.valueOf(z3), H53.Y);
            case TYPE_UINT32_VALUE:
                GD0 gd5 = MayaForegroundService.T5;
                List list = AbstractC7482rp1.a;
                GD0.E(this.Q, AbstractC3708dj.j((String) this.R.getValue(), " ka marketing ka hisaab dikhao"));
                return UG2.a;
            case TYPE_ENUM_VALUE:
                AX0 ax0C = BX0.c(this.Q, BX0.a);
                List list2 = AbstractC7482rp1.a;
                this.R.setValue(ax0C);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                if (!AbstractC6761p73.b(this.Q)) {
                    this.R.setValue(Boolean.TRUE);
                }
                return UG2.a;
            case 16:
                List list3 = AbstractC8280uo.a;
                if (!AbstractC8280uo.b(this.Q)) {
                    this.R.setValue(Boolean.TRUE);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                this.R.setValue(Boolean.FALSE);
                this.Q.getSharedPreferences("maya_ring_ui", 0).edit().putBoolean("fsi_card_done", true).apply();
                return UG2.a;
            case TYPE_SINT64_VALUE:
                if (!AbstractC6761p73.b(this.Q)) {
                    this.R.setValue(Boolean.TRUE);
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Object obj2 = UG2.a;
                this.R.setValue("NOTIFICATION_ACCESS");
                Context context8 = this.Q;
                Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                C7191qj1.z("system screen");
                try {
                    context8.startActivity(intent.addFlags(268435456));
                    nu2 = obj2;
                } catch (Throwable th3) {
                    nu2 = new NU1(th3);
                }
                boolean z4 = nu2 instanceof NU1;
                return obj2;
            case 20:
                AbstractC8229uc3.b(this.Q, this.R, null);
                return UG2.a;
            case 21:
                this.R.setValue(AbstractC8646w93.c(this.Q));
                return UG2.a;
            default:
                Intent intent2 = new Intent("android.intent.action.SET_WALLPAPER");
                Context context9 = this.Q;
                this.R.setValue(Boolean.valueOf(!(AbstractC6761p73.d(context9, intent2) || AbstractC6761p73.d(context9, new Intent("android.service.wallpaper.LIVE_WALLPAPER_CHOOSER")))));
                return UG2.a;
        }
    }
}
