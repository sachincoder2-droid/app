package defpackage;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class MW2 {
    public static final MW2 a = new MW2();

    public final void a(C6608oa c6608oa) {
        ViewParent parent = c6608oa.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(c6608oa, c6608oa);
        }
    }
}
