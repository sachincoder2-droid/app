package defpackage;

import android.view.KeyEvent;

/* JADX INFO: renamed from: sF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7596sF0 {
    public final KeyEvent a;

    public /* synthetic */ C7596sF0(KeyEvent keyEvent) {
        this.a = keyEvent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7596sF0) {
            return AbstractC2894ag3.b(this.a, ((C7596sF0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.a + ')';
    }
}
