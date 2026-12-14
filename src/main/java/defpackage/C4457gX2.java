package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: gX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4457gX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4457gX2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4457gX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4457gX2 c4457gX2 = new C4457gX2(this.T, interfaceC4174fU);
        c4457gX2.S = obj;
        return c4457gX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        LJ2 lj2H;
        ArrayList arrayList;
        Gg3.i(obj);
        Context context = this.T;
        try {
            C2203Ve1 c2203Ve1E = C2203Ve1.o.e(context);
            synchronized (c2203Ve1E.e) {
                lj2H = c2203Ve1E.h();
            }
            Map mapO = AbstractC3137bb3.o(new C4586h10(lj2H.c, 2));
            BL1 bl1 = lj2H.a;
            List<JJ2> listK0 = AbstractC6552oM.k0(lj2H.b, new C4189fX2(0));
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listK0, 10));
            for (JJ2 jj2 : listK0) {
                Integer num = (Integer) mapO.get(new Long(jj2.a));
                arrayList2.add(new C5911ly1(jj2, new Integer(num != null ? num.intValue() : 0)));
            }
            C6630oe1 c6630oe1F = C6630oe1.r.f(context);
            synchronized (c6630oe1F.e) {
                List listG = c6630oe1F.g();
                arrayList = new ArrayList();
                for (Object obj2 : listG) {
                    if (((C3952ee1) obj2).b()) {
                        arrayList.add(obj2);
                    }
                }
            }
            nu1 = AbstractC6820pM.i(bl1, arrayList2, AbstractC6552oM.k0(arrayList, new C4189fX2(1)), Boolean.valueOf(c2203Ve1E.d()));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
