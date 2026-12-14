package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Ma0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1250Ma0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1250Ma0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC0139Bi0;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        switch (this.P) {
            case 0:
                interfaceC0139Bi0.k((Set) interfaceC6123mk1.getValue());
                break;
            case 1:
                interfaceC0139Bi0.k((String) interfaceC6123mk1.getValue());
                break;
            case 2:
                interfaceC6123mk1.setValue(Boolean.FALSE);
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k("play_room");
                }
                break;
            case 3:
                Map map = AbstractC5257jX0.a;
                interfaceC0139Bi0.k(AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString());
                break;
            case 4:
                interfaceC0139Bi0.k((String) interfaceC6123mk1.getValue());
                break;
            case 5:
                interfaceC0139Bi0.k((String) interfaceC6123mk1.getValue());
                break;
            default:
                float f = AbstractC5693l82.a;
                interfaceC0139Bi0.k((String) interfaceC6123mk1.getValue());
                break;
        }
        return ug2;
    }
}
