package defpackage;

import android.accessibilityservice.InputMethod;
import android.view.inputmethod.SurroundingText;

/* JADX INFO: renamed from: Dz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0415Dz0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C0623Fz0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0415Dz0(C0623Fz0 c0623Fz0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0623Fz0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0415Dz0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0415Dz0 c0415Dz0 = new C0415Dz0(this.T, interfaceC4174fU);
        c0415Dz0.S = obj;
        return c0415Dz0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        SurroundingText surroundingText;
        Gg3.i(obj);
        try {
            InputMethod inputMethodG = this.T.g();
            nu1 = (inputMethodG == null || (currentInputConnection = inputMethodG.getCurrentInputConnection()) == null || (surroundingText = currentInputConnection.getSurroundingText(4000, 4000, 0)) == null) ? null : surroundingText.getText();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
