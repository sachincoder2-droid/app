package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class HD1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HD1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.T;
        InterfaceC6123mk1 interfaceC6123mk2 = this.S;
        InterfaceC6123mk1 interfaceC6123mk3 = this.R;
        InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
        switch (this.P) {
            case 0:
                String str = (String) obj;
                interfaceC6123mk4.setValue(null);
                if (!MD1.c(interfaceC6123mk3)) {
                    interfaceC6123mk1.setValue(str);
                } else {
                    interfaceC6123mk2.setValue(str);
                }
                break;
            case 1:
                interfaceC6123mk4.setValue((String) obj);
                AbstractC6827pN2.k(interfaceC6123mk3, false);
                interfaceC6123mk2.setValue(null);
                interfaceC6123mk1.setValue(null);
                break;
            default:
                ArrayList arrayList = AbstractC6827pN2.a;
                interfaceC6123mk4.setValue((String) obj);
                AbstractC6827pN2.k(interfaceC6123mk3, false);
                interfaceC6123mk2.setValue(null);
                interfaceC6123mk1.setValue(null);
                break;
        }
        return ug2;
    }
}
