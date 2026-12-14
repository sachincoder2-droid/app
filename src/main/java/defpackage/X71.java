package defpackage;

import android.content.Context;
import android.provider.Settings;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class X71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ WM0 U;
    public final /* synthetic */ C4205fb1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X71(MayaForegroundService mayaForegroundService, WM0 wm0, C4205fb1 c4205fb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = wm0;
        this.V = c4205fb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((X71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new X71(this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:78:0x0169  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C8486va2 c8486va2;
        boolean z;
        String str;
        String str2;
        Object objD;
        C3724dn c3724dn;
        String str3;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3456cn c3456cn = C3456cn.a;
            Context applicationContext = this.T.getApplicationContext();
            this.S = 1;
            obj = c3456cn.a(applicationContext, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        GB2 gb2 = (GB2) this.U.p.O.getValue();
        C2129Um c2129Um = C2129Um.a;
        String str4 = this.V.U;
        String str5 = this.T.a3.O;
        MayaForegroundService mayaForegroundService = this.T;
        Iterator it = C2129Um.c((List) obj, str4, str5, gb2).iterator();
        while (true) {
            if (!it.hasNext()) {
                c8486va2 = null;
                break;
            }
            C3724dn c3724dn2 = (C3724dn) it.next();
            ConcurrentHashMap concurrentHashMap = AbstractC7740sn.a;
            LinkedHashSet linkedHashSetD = AbstractC7740sn.d(mayaForegroundService.getApplicationContext(), c3724dn2);
            if (AbstractC7740sn.e(linkedHashSetD)) {
                c8486va2 = new C8486va2(c3724dn2, linkedHashSetD);
                break;
            }
        }
        boolean zD = AbstractC6384ni3.d(this.T.getApplicationContext());
        boolean z2 = !Ke3.c(this.T.getApplicationContext()).b();
        C4205fb1 c4205fb1 = this.V;
        boolean z3 = c4205fb1.T || (zD && !c4205fb1.X) || z2;
        boolean z4 = c4205fb1.W;
        boolean z5 = c4205fb1.Y;
        if (z4) {
            Set set = CC2.a;
            z = CC2.a(gb2, EnumC3872eL1.Q) && (!zD || z5) && !z2 && Settings.canDrawOverlays(this.T.getApplicationContext());
        }
        C3724dn c3724dn3 = MayaWallpaperService.O;
        C3724dn c3724dn4 = MayaWallpaperService.O;
        C3724dn c3724dn5 = c8486va2 != null ? c8486va2.a : null;
        if (c3724dn5 == null || (z3 && !z)) {
            c3724dn5 = c3724dn4 == null ? null : c3724dn4;
        }
        File file = AbstractC3806e6.a;
        String str6 = "(nobody)";
        if (c3724dn5 == null || (str = c3724dn5.a) == null) {
            str = "(nobody)";
        }
        if (c8486va2 != null && (c3724dn = c8486va2.a) != null && (str3 = c3724dn.a) != null) {
            str6 = str3;
        }
        if (c3724dn4 == null || (str2 = c3724dn4.a) == null) {
            str2 = "(none)";
        }
        String str7 = this.V.U;
        if (AbstractC8011tn2.o(str7)) {
            str7 = "(default)";
        }
        String str8 = this.T.a3.O;
        String lowerCase = gb2.name().toLowerCase(Locale.ROOT);
        StringBuilder sbN = AbstractC0094Ax.n("AVATAR prompt described=", str, " shown=", str6, " home_orb=");
        sbN.append(z3);
        sbN.append(" overlay=");
        sbN.append(z);
        sbN.append(" wallpaper=");
        sbN.append(str2);
        sbN.append(" wanted=");
        sbN.append((Object) str7);
        sbN.append(" persona=");
        sbN.append(str8);
        sbN.append(" tier=");
        sbN.append(lowerCase);
        AbstractC3806e6.c(sbN.toString());
        if (c3724dn5 == null) {
            objD = V50.O;
        } else if (c8486va2 == null) {
            ConcurrentHashMap concurrentHashMap2 = AbstractC7740sn.a;
            objD = AbstractC7740sn.d(this.T.getApplicationContext(), c3724dn5);
        } else {
            if (!AbstractC2894ag3.b(c8486va2.a.a, c3724dn5.a)) {
                c8486va2 = null;
            }
            if (c8486va2 == null || (objD = c8486va2.b) == null) {
                ConcurrentHashMap concurrentHashMap3 = AbstractC7740sn.a;
                objD = AbstractC7740sn.d(this.T.getApplicationContext(), c3724dn5);
            }
        }
        String str9 = c3724dn5 != null ? c3724dn5.e : null;
        if (str9 == null) {
            str9 = "";
        }
        return new C5911ly1(str9, objD);
    }
}
