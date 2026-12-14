package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.C0027Ag0;
import defpackage.C6748p50;
import defpackage.C6825pN0;
import defpackage.C7016q50;
import defpackage.C7398rW2;
import defpackage.C7551s50;
import defpackage.EA0;
import defpackage.InterfaceC6289nN0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements EA0 {
    @Override // defpackage.EA0
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.EA0
    public final /* bridge */ /* synthetic */ Object b(Context context) {
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object objP;
        C0027Ag0 c0027Ag0 = new C0027Ag0(new C7551s50(context, 0));
        c0027Ag0.b = 1;
        if (C6748p50.k == null) {
            synchronized (C6748p50.j) {
                try {
                    if (C6748p50.k == null) {
                        C6748p50.k = new C6748p50(c0027Ag0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C7398rW2 c7398rW2Y = C7398rW2.y(context);
        c7398rW2Y.getClass();
        synchronized (C7398rW2.T) {
            try {
                objP = ((HashMap) c7398rW2Y.P).get(ProcessLifecycleInitializer.class);
                if (objP == null) {
                    objP = c7398rW2Y.p(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C6825pN0 c6825pN0F = ((InterfaceC6289nN0) objP).f();
        c6825pN0F.a(new C7016q50(this, c6825pN0F));
    }
}
