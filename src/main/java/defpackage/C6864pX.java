package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: pX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6864pX implements EN {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3345cN1 P;

    public /* synthetic */ C6864pX(C3345cN1 c3345cN1, int i) {
        this.O = i;
        this.P = c3345cN1;
    }

    @Override // defpackage.EN
    public final Object h(C8890x5 c8890x5) {
        switch (this.O) {
            case 0:
                return new C7399rX((Context) c8890x5.b(Context.class), ((C1678Qd0) c8890x5.b(C1678Qd0.class)).c(), c8890x5.e(C3345cN1.a(C8289uq0.class)), c8890x5.f(NX.class), (Executor) c8890x5.h(this.P));
            default:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(this.P, c8890x5);
        }
    }
}
