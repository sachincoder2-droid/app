package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Fb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0527Fb0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0527Fb0(String str, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = str;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        String str = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        switch (this.P) {
            case 0:
                List list = AbstractC2190Vb0.b;
                interfaceC6123mk1.setValue(str);
                break;
            case 1:
                interfaceC6123mk1.setValue(str);
                break;
            case 2:
                interfaceC6123mk1.setValue(str);
                break;
            default:
                interfaceC6123mk1.setValue(str);
                break;
        }
        return ug2;
    }
}
