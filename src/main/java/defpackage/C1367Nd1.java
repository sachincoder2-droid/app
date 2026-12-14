package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Nd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1367Nd1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1367Nd1(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1367Nd1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1367Nd1 c1367Nd1 = new C1367Nd1(this.T, interfaceC4174fU);
        c1367Nd1.S = obj;
        return c1367Nd1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        EnumC1263Md1 enumC1263Md1;
        Gg3.i(obj);
        Context context = this.T;
        try {
            C7701se1 c7701se1 = C7701se1.a;
            int iA = C7701se1.a(context, null);
            boolean z = C7701se1.d(context) != null;
            boolean z2 = context.getSharedPreferences("memsearch", 0).getBoolean("fetched_slow", false);
            boolean zBooleanValue = ((Boolean) C2203Ve1.o.e(context).j.a()).booleanValue();
            EnumC1263Md1 enumC1263Md2 = EnumC1263Md1.FETCH;
            if (z) {
                enumC1263Md1 = EnumC1263Md1.HAVE_IT;
            } else if (iA != 1) {
                enumC1263Md1 = EnumC1263Md1.DEVICE;
            } else if (z2) {
                enumC1263Md1 = EnumC1263Md1.SLOW_BEFORE;
            } else {
                enumC1263Md1 = !zBooleanValue ? EnumC1263Md1.FREE : enumC1263Md2;
            }
            nu1 = Boolean.valueOf(enumC1263Md1 == enumC1263Md2);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Boolean.FALSE : nu1;
    }
}
