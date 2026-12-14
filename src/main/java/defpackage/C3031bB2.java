package defpackage;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: renamed from: bB2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3031bB2 {
    public static final C3031bB2 a = new C3031bB2();

    public final void a(ActionMode actionMode) {
        actionMode.invalidateContentRect();
    }

    public final ActionMode b(View view, ActionMode.Callback callback, int i) {
        return view.startActionMode(callback, i);
    }
}
