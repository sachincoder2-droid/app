package defpackage;

import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes.dex */
public final class N9 implements InterfaceC1401Nm {
    public final View a;
    public final C1921Sm b;
    public final AutofillManager c;

    public N9(View view, C1921Sm c1921Sm) {
        this.a = view;
        this.b = c1921Sm;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.".toString());
        }
        this.c = autofillManager;
        view.setImportantForAutofill(1);
    }
}
