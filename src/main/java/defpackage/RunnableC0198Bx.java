package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Bx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0198Bx implements Runnable {
    public final /* synthetic */ int O;
    public boolean P;
    public final Object Q;
    public final Object R;

    public RunnableC0198Bx(C6825pN0 c6825pN0, EnumC3077bN0 enumC3077bN0) {
        this.O = 1;
        this.Q = c6825pN0;
        this.R = enumC3077bN0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                ((Executor) this.Q).execute(new Z9(this, 7));
                break;
            default:
                if (!this.P) {
                    ((C6825pN0) this.Q).d((EnumC3077bN0) this.R);
                    this.P = true;
                }
                break;
        }
    }

    public RunnableC0198Bx(C0302Cx c0302Cx, Executor executor) {
        this.O = 0;
        this.R = c0302Cx;
        this.P = false;
        this.Q = executor;
    }
}
