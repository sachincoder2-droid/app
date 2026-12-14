package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MG0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC2077Tz Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MG0(C2181Uz c2181Uz, int i) {
        super(1);
        this.P = i;
        this.Q = c2181Uz;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                InterfaceC2077Tz interfaceC2077Tz = this.Q;
                if (interfaceC2077Tz.c()) {
                    interfaceC2077Tz.l(bool);
                }
                return UG2.a;
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                InterfaceC2077Tz interfaceC2077Tz2 = this.Q;
                if (interfaceC2077Tz2.c()) {
                    interfaceC2077Tz2.l(bool2);
                }
                return UG2.a;
            default:
                UG2 ug2 = UG2.a;
                this.Q.l(ug2);
                return ug2;
        }
    }
}
