package defpackage;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.media.AudioManager;
import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;

/* JADX INFO: renamed from: b21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2986b21 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaForegroundService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2986b21(MayaForegroundService mayaForegroundService, int i) {
        super(0);
        this.P = i;
        this.Q = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        ActivityInfo activityInfo;
        switch (this.P) {
            case 0:
                this.Q.j0 = 0;
                this.Q.w4 = 0;
                return UG2.a;
            case 1:
                return Boolean.valueOf(((AudioManager) this.Q.getSystemService("audio")).isMusicActive());
            case 2:
                return new C7504rv(this.Q.getApplicationContext());
            case 3:
                return new C5648kz2(this.Q.getApplicationContext());
            case 4:
                return new OS2(this.Q.getApplicationContext(), this.Q.N1);
            case 5:
                C3937eb1 c3937eb1 = this.Q.P;
                return (c3937eb1 == null || !c3937eb1.g0()) ? "live" : "agentic";
            case 6:
                return C9169y70.h.E(this.Q.getApplicationContext());
            case 7:
                return new P70(this.Q.getApplicationContext());
            case 8:
                if (this.Q.r0) {
                    C7504rv c7504rvL2 = this.Q.l2();
                    c7504rvL2.f = AbstractC5030if3.f(c7504rvL2.d, null, 0, new C6701ov(c7504rvL2, new C11(this.Q, 6), null), 3);
                } else {
                    this.Q.k3();
                }
                return UG2.a;
            case 9:
                try {
                    ResolveInfo resolveInfoResolveActivity = this.Q.getPackageManager().resolveActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 65536);
                    nu1 = (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) ? activityInfo.packageName : null;
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                return (String) (nu1 instanceof NU1 ? null : nu1);
            case 10:
                return new C8014to1(this.Q.getApplicationContext());
            case 11:
                MayaForegroundService mayaForegroundService = this.Q;
                GD0 gd0 = MayaForegroundService.T5;
                C0686Gp c0686GpC = Ke3.c(mayaForegroundService.getApplicationContext());
                File file = AbstractC3806e6.a;
                PU1.f("POWER flip -> ", c0686GpC.e());
                C1496Oj2 c1496Oj2 = mayaForegroundService.W1;
                if (c1496Oj2 != null) {
                    C0582Fp c0582Fp = (C0582Fp) c0686GpC.c;
                    c1496Oj2.t = !c0582Fp.a || c0582Fp.d;
                }
                C2544Yl2 c2544Yl2 = mayaForegroundService.e2;
                c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
                AbstractC5030if3.f(mayaForegroundService.O, null, 0, new H11(mayaForegroundService, c0686GpC, null), 3);
                if (!c0686GpC.c() && mayaForegroundService.e0 && mayaForegroundService.P == null) {
                    mayaForegroundService.w3("battery saver");
                }
                return UG2.a;
            case 12:
                long j = this.Q.R0;
                long jMin = 0;
                if (this.Q.P != null && j != 0) {
                    jMin = Math.min(SystemClock.elapsedRealtime() - j, System.currentTimeMillis() - this.Q.Q0);
                }
                return Long.valueOf(jMin);
            case TYPE_UINT32_VALUE:
                MayaForegroundService mayaForegroundService2 = this.Q;
                AbstractC5030if3.f(mayaForegroundService2.O, null, 0, new W41(mayaForegroundService2, null), 3);
                AbstractC5030if3.f(mayaForegroundService2.O, null, 0, new E81(mayaForegroundService2, null), 3);
                return UG2.a;
            case TYPE_ENUM_VALUE:
                MayaForegroundService mayaForegroundService3 = this.Q;
                AbstractC5030if3.f(mayaForegroundService3.O, null, 0, new E81(mayaForegroundService3, null), 3);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                this.Q.N0 = System.currentTimeMillis();
                return UG2.a;
            case 16:
                MayaForegroundService mayaForegroundService4 = this.Q;
                return new C6518oD1(mayaForegroundService4.getApplicationContext(), new C11(mayaForegroundService4, 13));
            case TYPE_SINT32_VALUE:
                return new NM1(this.Q.getApplicationContext());
            case TYPE_SINT64_VALUE:
                C3937eb1 c3937eb2 = this.Q.P;
                if (c3937eb2 != null) {
                    byte[] bArr = C8711wQ.m;
                    if (!c3937eb2.K0()) {
                        c3937eb2.T0 = SystemClock.elapsedRealtime();
                        GM2 gm2 = c3937eb2.X;
                        (gm2 != null ? gm2 : null).a(bArr);
                    }
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                MayaForegroundService mayaForegroundService5 = this.Q;
                mayaForegroundService5.u5.a();
                mayaForegroundService5.t5.post(new Z9(mayaForegroundService5, 27));
                return UG2.a;
            case 20:
                MayaForegroundService mayaForegroundService6 = this.Q;
                GD0 gd1 = MayaForegroundService.T5;
                mayaForegroundService6.l2().h();
                this.Q.s0 = false;
                return UG2.a;
            case 21:
                return S72.g.d(this.Q.getApplicationContext()).d();
            case 22:
                return S72.g.d(this.Q.getApplicationContext()).f();
            case 23:
                return S72.g.d(this.Q.getApplicationContext()).o();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return this.Q.S;
            case 25:
                return this.Q.S;
            case 26:
                C2608Zb2 c2608Zb2E = C5281jc2.g.p(this.Q.getApplicationContext()).e("youtube-script");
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
            case 27:
                GD0 gd2 = MayaForegroundService.T5;
                return Boolean.valueOf(this.Q.E2());
            case 28:
                return Boolean.valueOf(WM0.w.v(this.Q.getApplicationContext()).s());
            default:
                GD0 gd3 = MayaForegroundService.T5;
                this.Q.y3();
                return UG2.a;
        }
    }
}
