package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: renamed from: kO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5489kO0 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ AbstractC6293nO0 P;

    public /* synthetic */ RunnableC5489kO0(AbstractC6293nO0 abstractC6293nO0, int i) {
        this.O = i;
        this.P = abstractC6293nO0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC6293nO0 abstractC6293nO0 = this.P;
        switch (this.O) {
            case 0:
                C7974tf1 c7974tf1 = abstractC6293nO0.Q;
                if (c7974tf1 != null) {
                    c7974tf1.setListSelectionHidden(true);
                    c7974tf1.requestLayout();
                }
                break;
            default:
                C7974tf1 c7974tf2 = abstractC6293nO0.Q;
                if (c7974tf2 != null) {
                    Field field = EL2.a;
                    if (c7974tf2.isAttachedToWindow() && abstractC6293nO0.Q.getCount() > abstractC6293nO0.Q.getChildCount() && abstractC6293nO0.Q.getChildCount() <= Integer.MAX_VALUE) {
                        abstractC6293nO0.j0.setInputMethodMode(2);
                        abstractC6293nO0.a();
                        break;
                    }
                }
                break;
        }
    }
}
