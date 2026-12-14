package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: p92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6770p92 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ BU0 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6770p92(BU0 bu0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = bu0;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6770p92) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6770p92(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        InterfaceC6123mk1 interfaceC6123mk1 = this.T;
        boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
        UG2 ug2 = UG2.a;
        if (!zBooleanValue) {
            InterfaceC6123mk1 interfaceC6123mk2 = this.U;
            if (!((List) interfaceC6123mk2.getValue()).isEmpty()) {
                Y82 y82 = (Y82) AbstractC6552oM.I((List) interfaceC6123mk2.getValue());
                interfaceC6123mk2.setValue(AbstractC6552oM.D((List) interfaceC6123mk2.getValue(), 1));
                if (AbstractC5045ii3.b(y82, new C6502o92(this.V, 0))) {
                    return ug2;
                }
                interfaceC6123mk1.setValue(Boolean.TRUE);
                this.S.f(y82.d.toArray(new String[0]));
            }
        }
        return ug2;
    }
}
