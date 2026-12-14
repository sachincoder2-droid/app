package androidx.profileinstaller;

import android.content.Context;
import defpackage.C7592sE0;
import defpackage.EA0;
import defpackage.NL1;
import defpackage.RunnableC6485o60;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements EA0 {
    @Override // defpackage.EA0
    public final List a() {
        return Collections.emptyList();
    }

    @Override // defpackage.EA0
    public final Object b(Context context) {
        NL1.a(new RunnableC6485o60(28, this, context.getApplicationContext()));
        return new C7592sE0();
    }
}
