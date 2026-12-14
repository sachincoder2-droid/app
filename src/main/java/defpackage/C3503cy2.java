package defpackage;

import android.app.DownloadManager;
import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: cy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3503cy2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3503cy2(Context context, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3503cy2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3503cy2 c3503cy2 = new C3503cy2(this.U, this.V, interfaceC4174fU);
        c3503cy2.T = obj;
        return c3503cy2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c6  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        C5911ly1 c5911ly1;
        int i;
        EnumC1552Ox2 enumC1552Ox2;
        String strName;
        XU xu = XU.O;
        int i2 = this.S;
        if (i2 == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        do {
            C3770dy2 c3770dy2 = C3770dy2.a;
            AbstractC2176Ux2 abstractC2176Ux2H = C3770dy2.h(this.V, this.U);
            C2544Yl2 c2544Yl2 = C3770dy2.c;
            c2544Yl2.getClass();
            c2544Yl2.j(null, abstractC2176Ux2H);
            boolean z = abstractC2176Ux2H instanceof C2072Tx2;
            UG2 ug2 = UG2.a;
            if (z) {
                AbstractC3806e6.c("TERMUX get download done");
                C3770dy2.f(this.U);
                return ug2;
            }
            if (abstractC2176Ux2H instanceof C1760Qx2) {
                C5911ly1 c5911ly2 = C3770dy2.g;
                String lowerCase = (c5911ly2 == null || (enumC1552Ox2 = (EnumC1552Ox2) c5911ly2.P) == null || (strName = enumC1552Ox2.name()) == null) ? "restored" : strName.toLowerCase(Locale.ROOT);
                File file = AbstractC3806e6.a;
                C1760Qx2 c1760Qx2 = (C1760Qx2) abstractC2176Ux2H;
                AbstractC0094Ax.y(AbstractC1329Mu.l("TERMUX get download -> ", C3770dy2.h, AbstractC9355yo2.p(c1760Qx2.a).toLowerCase(Locale.ROOT), " reason=", " route="), lowerCase);
                C3770dy2.b(this.U);
                if (c5911ly2 != null) {
                    Set set = AbstractC2280Vx2.a;
                    C1448Nx2 c1448Nx2 = (C1448Nx2) c5911ly2.O;
                    EnumC1552Ox2 enumC1552Ox3 = (EnumC1552Ox2) c5911ly2.P;
                    if (c1760Qx2.a != 3) {
                        c5911ly1 = null;
                    } else {
                        ArrayList arrayListA = c1448Nx2.a();
                        Iterator it = arrayListA.iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i3 = -1;
                                break;
                            }
                            if (((C5911ly1) it.next()).O == enumC1552Ox3) {
                                break;
                            }
                            i3++;
                        }
                        if (i3 < 0 || (i = i3 + 1) >= arrayListA.size()) {
                            c5911ly1 = null;
                        } else {
                            c5911ly1 = (C5911ly1) arrayListA.get(i);
                        }
                    }
                } else {
                    c5911ly1 = null;
                }
                if (c5911ly2 == null || c5911ly1 == null) {
                    C3770dy2 c3770dy3 = C3770dy2.a;
                    C3770dy2.g = null;
                } else {
                    Context context = this.U;
                    long j = this.V;
                    try {
                        C3770dy2 c3770dy4 = C3770dy2.a;
                        new Integer(((DownloadManager) context.getSystemService("download")).remove(j));
                    } catch (Throwable unused) {
                    }
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TERMUX get retry route=".concat(((EnumC1552Ox2) c5911ly1.O).name().toLowerCase(Locale.ROOT)));
                    C2544Yl2 c2544Yl3 = C3770dy2.c;
                    C1656Px2 c1656Px2 = new C1656Px2(0L, ((C1448Nx2) c5911ly2.O).b);
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, c1656Px2);
                    C3770dy2.a.d(this.U, (C1448Nx2) c5911ly2.O, c5911ly1);
                }
                return ug2;
            }
            this.T = wu;
            this.S = 1;
        } while (R03.b(1000L, this) != xu);
        return xu;
    }
}
