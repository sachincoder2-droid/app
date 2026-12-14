package defpackage;

import android.text.Editable;

/* JADX INFO: renamed from: v50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8355v50 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile C8355v50 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new C7995tj2(cls, charSequence) : super.newEditable(charSequence);
    }
}
