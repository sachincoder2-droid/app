package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: uj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8262uj1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8890x5 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8262uj1(C8890x5 c8890x5, int i) {
        super(0);
        this.P = i;
        this.Q = c8890x5;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object obj;
        InterfaceC6983py1 interfaceC6983py1;
        Object obj2;
        InterfaceC6983py1 interfaceC6983py2;
        switch (this.P) {
            case 0:
                ArrayList arrayList = (ArrayList) this.Q.f;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fI = ((C6715oy1) obj3).a.i();
                    int iF = AbstractC6820pM.f(arrayList);
                    int i = 1;
                    if (1 <= iF) {
                        while (true) {
                            Object obj4 = arrayList.get(i);
                            float fI2 = ((C6715oy1) obj4).a.i();
                            if (Float.compare(fI, fI2) < 0) {
                                obj3 = obj4;
                                fI = fI2;
                            }
                            if (i != iF) {
                                i++;
                            }
                        }
                    }
                    obj = obj3;
                }
                C6715oy1 c6715oy1 = (C6715oy1) obj;
                return Float.valueOf((c6715oy1 == null || (interfaceC6983py1 = c6715oy1.a) == null) ? 0.0f : interfaceC6983py1.i());
            default:
                ArrayList arrayList2 = (ArrayList) this.Q.f;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fA = ((C6715oy1) obj5).a.a();
                    int iF2 = AbstractC6820pM.f(arrayList2);
                    int i2 = 1;
                    if (1 <= iF2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i2);
                            float fA2 = ((C6715oy1) obj6).a.a();
                            if (Float.compare(fA, fA2) < 0) {
                                obj5 = obj6;
                                fA = fA2;
                            }
                            if (i2 != iF2) {
                                i2++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                C6715oy1 c6715oy2 = (C6715oy1) obj2;
                return Float.valueOf((c6715oy2 == null || (interfaceC6983py2 = c6715oy2.a) == null) ? 0.0f : interfaceC6983py2.a());
        }
    }
}
