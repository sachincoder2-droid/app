package defpackage;

import android.text.StaticLayout;

/* JADX INFO: renamed from: nm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6400nm2 {
    public static final boolean a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i, int i2) {
        builder.setLineBreakConfig(AbstractC6132mm2.a().setLineBreakStyle(i).setLineBreakWordStyle(i2).build());
    }
}
