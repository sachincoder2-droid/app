package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ok0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6658ok0 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public final /* synthetic */ C7194qk0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ String W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6658ok0(C7194qk0 c7194qk0, String str, boolean z, String str2, long j, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.T = c7194qk0;
        this.U = str;
        this.V = z;
        this.W = str2;
        this.X = j;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.S) {
            case 0:
                String str = this.W;
                long j = this.X;
                return new C6658ok0(this.T, this.U, this.V, str, j, (InterfaceC4174fU) obj, 0).u(UG2.a);
            default:
                String str2 = this.W;
                long j2 = this.X;
                return new C6658ok0(this.T, this.U, this.V, str2, j2, (InterfaceC4174fU) obj, 1).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                List list = C7194qk0.d;
                return C7194qk0.a(this.T, this.U, this.V, C7194qk0.d, this.W, this.X, false);
            default:
                Gg3.i(obj);
                List list2 = C7194qk0.d;
                ArrayList arrayListD0 = AbstractC6552oM.d0(AbstractC6552oM.I(list2), AbstractC6552oM.D(list2, 1));
                return C7194qk0.a(this.T, this.U, this.V, arrayListD0, this.W, this.X, true);
        }
    }
}
