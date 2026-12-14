package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class G82 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G82(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.S;
        InterfaceC6123mk1 interfaceC6123mk2 = this.R;
        InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
        switch (this.P) {
            case 0:
                interfaceC6123mk3.setValue((String) obj);
                interfaceC6123mk2.setValue(Boolean.FALSE);
                interfaceC6123mk1.setValue(null);
                break;
            case 1:
                ArrayList arrayList = AbstractC6827pN2.a;
                interfaceC6123mk3.setValue((String) obj);
                AbstractC6827pN2.k(interfaceC6123mk2, false);
                interfaceC6123mk1.setValue(null);
                break;
            default:
                ArrayList arrayList2 = AbstractC6827pN2.a;
                interfaceC6123mk3.setValue((String) obj);
                AbstractC6827pN2.k(interfaceC6123mk2, false);
                interfaceC6123mk1.setValue(null);
                break;
        }
        return ug2;
    }
}
