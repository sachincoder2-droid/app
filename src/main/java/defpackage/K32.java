package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K32 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3532d42 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K32(C3532d42 c3532d42, int i) {
        super(1);
        this.P = i;
        this.Q = c3532d42;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object value;
        switch (this.P) {
            case 0:
                E32 e32 = E32.a;
                E32.c = true;
                return new P2(this.Q, 16);
            case 1:
                this.Q.f = (C9653zw0) obj;
                return UG2.a;
            default:
                String str = (String) obj;
                C2544Yl2 c2544Yl2 = this.Q.h;
                do {
                    value = c2544Yl2.getValue();
                } while (!c2544Yl2.h(value, C4335g42.a((C4335g42) value, null, null, null, 0.0f, 0, null, null, null, null, str, 511)));
                return UG2.a;
        }
    }
}
