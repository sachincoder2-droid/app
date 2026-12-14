package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class LV extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ LV(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.a) {
            case 0:
                MV mv = (MV) this.b;
                mv.O = true;
                mv.notifyDataSetChanged();
                break;
            default:
                AbstractC6293nO0 abstractC6293nO0 = (AbstractC6293nO0) this.b;
                if (abstractC6293nO0.j0.isShowing()) {
                    abstractC6293nO0.a();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.a) {
            case 0:
                MV mv = (MV) this.b;
                mv.O = false;
                mv.notifyDataSetInvalidated();
                break;
            default:
                ((AbstractC6293nO0) this.b).dismiss();
                break;
        }
    }
}
