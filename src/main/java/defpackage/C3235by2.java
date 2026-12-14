package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: by2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3235by2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3235by2(Context context, Context context2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = context2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3235by2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3235by2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        File externalFilesDir;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            }
            if (i == 2) {
                Gg3.i(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        C3770dy2 c3770dy2 = C3770dy2.a;
        Context context = this.T;
        c3770dy2.g(context);
        C2544Yl2 c2544Yl2 = C3770dy2.c;
        AbstractC2176Ux2 abstractC2176Ux2 = (AbstractC2176Ux2) c2544Yl2.getValue();
        if (abstractC2176Ux2 instanceof C1656Px2) {
            return ug2;
        }
        if (abstractC2176Ux2 instanceof C2072Tx2 ? true : abstractC2176Ux2 instanceof C1968Sx2) {
            C6946pp0 c6946pp0 = AbstractC8996xU0.a;
            C2968ay2 c2968ay2 = new C2968ay2(context, this.U, null);
            this.S = 1;
            return AbstractC5030if3.h(c6946pp0, c2968ay2, this) == xu ? xu : ug2;
        }
        C1864Rx2 c1864Rx2 = C1864Rx2.a;
        c2544Yl2.getClass();
        c2544Yl2.j(null, c1864Rx2);
        this.S = 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            KT1 kt1 = new KT1();
            kt1.f("https://api.github.com/repos/HunterisLive-1/Turmux-setup/releases/latest");
            kt1.c.g("Accept", "application/vnd.github+json");
            kt1.c.g("User-Agent", "Maya-Android");
            GU1 gu1F = ((C4273fq1) C3770dy2.i.getValue()).b(kt1.a()).f();
            try {
                if (gu1F.c()) {
                    Set set = AbstractC2280Vx2.a;
                    C6026mO1 c6026mO1 = gu1F.U;
                    String strY = c6026mO1 != null ? c6026mO1.y() : null;
                    if (strY == null) {
                        strY = "";
                    }
                    nu1 = AbstractC2280Vx2.a(strY);
                } else {
                    nu1 = null;
                }
                AbstractC8254uh3.a(gu1F, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        boolean z = nu1 instanceof NU1;
        if (z) {
            nu1 = null;
        }
        C1448Nx2 c1448Nx2 = (C1448Nx2) nu1;
        C2544Yl2 c2544Yl3 = C3770dy2.c;
        if (c1448Nx2 == null) {
            int i2 = z ? 1 : 2;
            File file = AbstractC3806e6.a;
            StringBuilder sbM = AbstractC0094Ax.m("TERMUX get find -> ", AbstractC9355yo2.p(i2).toLowerCase(Locale.ROOT), " in ", SystemClock.elapsedRealtime() - jElapsedRealtime);
            sbM.append("ms");
            AbstractC3806e6.c(sbM.toString());
            C1760Qx2 c1760Qx2 = new C1760Qx2(i2);
            c2544Yl3.getClass();
            c2544Yl3.j(null, c1760Qx2);
        } else {
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    externalFilesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                } else {
                    externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                    if (externalFilesDir == null) {
                        externalFilesDir = context.getFilesDir();
                    }
                }
                if (!externalFilesDir.exists()) {
                    externalFilesDir = Environment.getExternalStorageDirectory();
                }
                nu2 = Long.valueOf(new StatFs(externalFilesDir.getPath()).getAvailableBytes());
            } catch (Throwable th4) {
                nu2 = new NU1(th4);
            }
            if (nu2 instanceof NU1) {
                nu2 = Long.MAX_VALUE;
            }
            if (((Number) nu2).longValue() < Math.max(136314880L, c1448Nx2.b + 16777216)) {
                AbstractC3806e6.c("TERMUX get find -> no_space");
                C1760Qx2 c1760Qx3 = new C1760Qx2(4);
                c2544Yl3.getClass();
                c2544Yl3.j(null, c1760Qx3);
            } else {
                c3770dy2.d(context, c1448Nx2, (C5911ly1) AbstractC6552oM.I(c1448Nx2.a()));
            }
        }
        return ug2 == xu ? xu : ug2;
    }
}
