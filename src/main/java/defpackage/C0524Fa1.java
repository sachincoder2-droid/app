package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Fa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0524Fa1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5766lQ1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0524Fa1(C5766lQ1 c5766lQ1, int i) {
        super(1);
        this.P = i;
        this.Q = c5766lQ1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.O = (String) obj;
                return UG2.a;
            case 1:
                C8417vJ1 c8417vJ1 = (C8417vJ1) obj;
                C5766lQ1 c5766lQ1 = this.Q;
                Object obj2 = c5766lQ1.O;
                if (obj2 == null && c8417vJ1.d0) {
                    c5766lQ1.O = c8417vJ1;
                } else if (obj2 != null && c8417vJ1.c0 && c8417vJ1.d0) {
                    c5766lQ1.O = c8417vJ1;
                }
                return Boolean.TRUE;
            case 2:
                C8417vJ1 c8417vJ2 = (C8417vJ1) obj;
                EnumC2779aF2 enumC2779aF2 = EnumC2779aF2.O;
                if (!c8417vJ2.d0) {
                    return enumC2779aF2;
                }
                this.Q.O = c8417vJ2;
                return c8417vJ2.c0 ? EnumC2779aF2.P : enumC2779aF2;
            case 3:
                C8417vJ1 c8417vJ3 = (C8417vJ1) obj;
                if (c8417vJ3.c0 && c8417vJ3.d0) {
                    this.Q.O = c8417vJ3;
                }
                return Boolean.TRUE;
            default:
                C3332cK0 c3332cK0 = ((C3314cF2) ((InterfaceC3047bF2) obj)).b0;
                C5766lQ1 c5766lQ2 = this.Q;
                List listK = (List) c5766lQ2.O;
                if (listK != null) {
                    listK.add(c3332cK0);
                } else {
                    listK = AbstractC6820pM.k(c3332cK0);
                }
                c5766lQ2.O = listK;
                return EnumC2779aF2.P;
        }
    }
}
