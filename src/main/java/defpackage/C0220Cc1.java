package defpackage;

import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Cc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0220Cc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ List T;
    public final /* synthetic */ C4205fb1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ GB2 W;
    public final /* synthetic */ MayaWallpaperService X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0220Cc1(String str, List list, C4205fb1 c4205fb1, String str2, GB2 gb2, MayaWallpaperService mayaWallpaperService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = list;
        this.U = c4205fb1;
        this.V = str2;
        this.W = gb2;
        this.X = mayaWallpaperService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0220Cc1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0220Cc1(this.S, this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0012  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        C8486va2 c8486va2;
        Gg3.i(obj);
        String str = this.S;
        boolean zO = AbstractC8011tn2.o(str);
        GB2 gb2 = this.W;
        List list = this.T;
        C8486va2 c8486va3 = null;
        MayaWallpaperService mayaWallpaperService = this.X;
        if (zO) {
            c8486va2 = null;
        } else {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((C3724dn) next).a, str));
            C3724dn c3724dn = (C3724dn) next;
            if (c3724dn != null) {
                Set set = CC2.a;
                if (!CC2.a(gb2, EnumC3872eL1.Q) && CC2.b(c3724dn.f) != GB2.O) {
                    c3724dn = null;
                }
                if (c3724dn != null) {
                    ConcurrentHashMap concurrentHashMap = AbstractC7740sn.a;
                    LinkedHashSet linkedHashSetD = AbstractC7740sn.d(mayaWallpaperService.getApplicationContext(), c3724dn);
                    c8486va2 = new C8486va2(c3724dn, linkedHashSetD);
                    if (!AbstractC7740sn.e(linkedHashSetD)) {
                        c8486va2 = null;
                    }
                } else {
                    c8486va2 = null;
                }
            } else {
                c8486va2 = null;
            }
        }
        if (c8486va2 != null) {
            return c8486va2;
        }
        C2129Um c2129Um = C2129Um.a;
        for (C3724dn c3724dn2 : C2129Um.c(list, this.U.U, this.V, gb2)) {
            ConcurrentHashMap concurrentHashMap2 = AbstractC7740sn.a;
            LinkedHashSet linkedHashSetD2 = AbstractC7740sn.d(mayaWallpaperService.getApplicationContext(), c3724dn2);
            if (AbstractC7740sn.e(linkedHashSetD2)) {
                c8486va3 = new C8486va2(c3724dn2, linkedHashSetD2);
                break;
            }
        }
        return c8486va3;
    }
}
