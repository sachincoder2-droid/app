package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class H50 extends AbstractC6212n50 {
    public final WeakReference a;

    public H50(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // defpackage.AbstractC6212n50
    public final void b() {
        I50.a((EditText) this.a.get(), 1);
    }
}
