package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.Settings;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E0(NM nm, Context context, int i) {
        super(0);
        this.P = i;
        this.Q = context;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        Object nu2;
        int i = 0;
        switch (this.P) {
            case 0:
                AbstractC3702dh3.b(this.Q, "https://getmaya.online/contact");
                return UG2.a;
            case 1:
                AbstractC6761p73.b(this.Q);
                return UG2.a;
            case 2:
                C3775e c3775e = C3775e.a;
                C3775e.i(this.Q);
                return UG2.a;
            case 3:
                AbstractC6761p73.a(this.Q);
                return UG2.a;
            case 4:
                C4059f3 c4059f3 = C4059f3.a;
                C4059f3.e.execute(new RunnableC3256c3(this.Q.getApplicationContext(), i));
                return UG2.a;
            case 5:
                C4059f3 c4059f4 = C4059f3.a;
                C4059f3.e.execute(new RunnableC3256c3(this.Q.getApplicationContext(), i));
                return UG2.a;
            case 6:
                List list = AbstractC8280uo.a;
                AbstractC8280uo.b(this.Q);
                return UG2.a;
            case 7:
                Object obj = UG2.a;
                Context context = this.Q;
                try {
                    context.startActivity(new Intent("android.service.wallpaper.CHANGE_LIVE_WALLPAPER").putExtra("android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT", new ComponentName(context, (Class<?>) MayaWallpaperService.class)).addFlags(268435456));
                    nu1 = obj;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (!(!(nu1 instanceof NU1))) {
                    try {
                        context.startActivity(new Intent("android.service.wallpaper.LIVE_WALLPAPER_CHOOSER").addFlags(268435456));
                        break;
                    } catch (Throwable unused) {
                    }
                }
                return obj;
            case 8:
                return Long.valueOf(this.Q.getApplicationContext().getSharedPreferences("maya_agentic", 0).getLong("llm_stand_in_at", 0L));
            case 9:
                return AbstractC8646w93.b(this.Q);
            case 10:
                C7833t8 c7833t8 = C7833t8.a;
                Context context2 = this.Q;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    nu2 = Integer.valueOf(Settings.Global.getInt(context2.getContentResolver(), "boot_count", -1));
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = -1;
                }
                return new C7338rH2(((Number) nu2).intValue(), jCurrentTimeMillis, jElapsedRealtime);
            case 11:
                AbstractC3702dh3.b(this.Q, "https://aistudio.google.com/apikey");
                return UG2.a;
            case 12:
                C2608Zb2 c2608Zb2E = C5281jc2.g.p(this.Q).e("web-design");
                if (c2608Zb2E == null) {
                    return null;
                }
                if (!c2608Zb2E.f) {
                    c2608Zb2E = null;
                }
                if (c2608Zb2E != null) {
                    return c2608Zb2E.c;
                }
                return null;
            case TYPE_UINT32_VALUE:
                return S72.g.d(this.Q).d();
            case TYPE_ENUM_VALUE:
                return S72.g.d(this.Q).f();
            case TYPE_SFIXED32_VALUE:
                return S72.g.d(this.Q).o();
            case 16:
                AbstractC3702dh3.b(this.Q, "https://console.deepgram.com/signup");
                return UG2.a;
            case TYPE_SINT32_VALUE:
                Context context3 = this.Q;
                try {
                    context3.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context3.getPackageName(), null)).addFlags(268435456));
                    break;
                } catch (Throwable unused2) {
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C3669db0 c3669db0 = AbstractC6078mb0.a;
                AbstractC6078mb0.c(this.Q);
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Context context4 = this.Q;
                try {
                    context4.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context4.getPackageName())).addFlags(268435456));
                    break;
                } catch (Throwable unused3) {
                }
                return UG2.a;
            case 20:
                WatchmanActivity watchmanActivity = WatchmanActivity.q0;
                Context context5 = this.Q;
                context5.startActivity(new Intent(context5, (Class<?>) WatchmanActivity.class).addFlags(268435456).putExtra("names", false));
                return UG2.a;
            case 21:
                C5582kj0 c5582kj0 = C5582kj0.a;
                C5582kj0.f(this.Q, C3169bi0.V);
                return UG2.a;
            case 22:
                C3775e c3775e2 = C3775e.a;
                C3775e.j(this.Q);
                return UG2.a;
            case 23:
                C3669db0 c3669db1 = AbstractC6078mb0.a;
                AbstractC6078mb0.c(this.Q);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C3669db0 c3669db2 = AbstractC6078mb0.a;
                AbstractC6078mb0.c(this.Q);
                return UG2.a;
            case 25:
                C1702Qj0 c1702Qj0 = C6390nk0.a;
                try {
                    C6390nk0.b(this.Q);
                    break;
                } catch (Throwable unused4) {
                }
                return UG2.a;
            case 26:
                return new C3186bm0(this.Q);
            case 27:
                GD0 gd0 = MayaForegroundService.T5;
                GD0.E(this.Q, "mere leads ki Excel bana do");
                return UG2.a;
            case 28:
                AbstractC3702dh3.b(this.Q, WM0.y);
                return UG2.a;
            default:
                GD0 gd1 = MayaForegroundService.T5;
                GD0.E(this.Q, "meri watchlist scan karo");
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E0(Context context, int i) {
        super(0);
        this.P = i;
        this.Q = context;
    }
}
