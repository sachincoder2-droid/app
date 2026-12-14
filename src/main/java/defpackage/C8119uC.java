package defpackage;

import java.util.List;

/* JADX INFO: renamed from: uC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8119uC extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8119uC(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC0555Fi0;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.S;
        InterfaceC6123mk1 interfaceC6123mk2 = this.R;
        switch (this.P) {
            case 0:
                EnumC4366gB enumC4366gB = (EnumC4366gB) interfaceC6123mk2.getValue();
                Boolean bool = (Boolean) interfaceC6123mk1.getValue();
                bool.booleanValue();
                interfaceC0555Fi0.j(enumC4366gB, bool);
                break;
            case 1:
                List list = AbstractC2190Vb0.b;
                interfaceC0555Fi0.j(AbstractC5868ln2.s0((String) interfaceC6123mk2.getValue()).toString(), (String) interfaceC6123mk1.getValue());
                break;
            default:
                interfaceC0555Fi0.j((String) interfaceC6123mk2.getValue(), (String) interfaceC6123mk1.getValue());
                break;
        }
        return ug2;
    }
}
