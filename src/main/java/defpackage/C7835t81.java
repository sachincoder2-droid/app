package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: t81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7835t81 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public int T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7835t81(C5724lG c5724lG, Context context, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.U = c5724lG;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new C7835t81((C5724lG) this.U, this.V, interfaceC4174fU, 0).u(UG2.a);
            default:
                return new C7835t81((C5724lG) this.U, this.V, interfaceC4174fU, 1).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z = false;
        Context context = this.V;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.U;
        XU xu = XU.O;
        switch (this.S) {
            case 0:
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = interfaceC0139Bi0.k(this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    AtomicLong atomicLong = LL0.c;
                    int[] iArr = C4103fC0.a;
                    if (LL0.a(C4103fC0.a(context), System.currentTimeMillis())) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            default:
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = interfaceC0139Bi0.k(this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    AtomicLong atomicLong2 = LL0.c;
                    int[] iArr2 = C4103fC0.a;
                    if (LL0.a(C4103fC0.a(context), System.currentTimeMillis())) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
