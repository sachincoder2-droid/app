package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: lP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5762lP1 implements XX1 {
    public final LinkedHashSet a = new LinkedHashSet();

    public C5762lP1(U70 u70) {
        u70.e("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.XX1
    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
