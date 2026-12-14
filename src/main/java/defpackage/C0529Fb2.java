package defpackage;

import android.content.Context;
import android.widget.Toast;
import java.io.IOException;

/* JADX INFO: renamed from: Fb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0529Fb2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C7955tb2 U;
    public final /* synthetic */ C3671db2 V;
    public final /* synthetic */ C1980Ta2 W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ C8322uy1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0529Fb2(Context context, C7955tb2 c7955tb2, C3671db2 c3671db2, C1980Ta2 c1980Ta2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c7955tb2;
        this.V = c3671db2;
        this.W = c1980Ta2;
        this.X = interfaceC0035Ai0;
        this.Y = interfaceC6123mk1;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
        this.b0 = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0529Fb2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0529Fb2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws IOException {
        XU xu = XU.O;
        int i = this.S;
        Context context = this.T;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.V.a;
            String str2 = this.W.a;
            this.S = 1;
            obj = AbstractC1984Tb2.h(context, this.U, str, str2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C5911ly1 c5911ly1 = (C5911ly1) obj;
        boolean zBooleanValue = ((Boolean) c5911ly1.O).booleanValue();
        String str3 = (String) c5911ly1.P;
        C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
        this.Y.setValue(Boolean.FALSE);
        this.Z.setValue(null);
        Toast.makeText(context, str3, 0).show();
        if (zBooleanValue) {
            this.a0.setValue(null);
            AbstractC6494o8.o(1, this.b0);
            this.X.a();
        }
        return UG2.a;
    }
}
