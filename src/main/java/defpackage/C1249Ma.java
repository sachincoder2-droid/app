package defpackage;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: renamed from: Ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1249Ma {
    public static final C1249Ma a = new C1249Ma();

    public static void a(ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        C7013q42 c7013q42;
        C6477o42 c6477o42;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        int i = 0;
        while (i < longSparseArray.size()) {
            int i2 = i + 1;
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponseL = V9.l(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseL != null && (value = viewTranslationResponseL.getValue("android:text")) != null && (text = value.getText()) != null && (c7013q42 = (C7013q42) viewOnAttachStateChangeListenerC1457Oa.b().f((int) jKeyAt)) != null && (c6477o42 = c7013q42.a) != null) {
                I0 i0 = (I0) Mh3.c(c6477o42.d, AbstractC4871i42.j);
                if (i0 != null && (interfaceC0139Bi0 = (InterfaceC0139Bi0) i0.b) != null) {
                }
            }
            i = i2;
        }
    }

    public final void b(ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        C6477o42 c6477o42;
        String strF;
        for (long j : jArr) {
            C7013q42 c7013q42 = (C7013q42) viewOnAttachStateChangeListenerC1457Oa.b().f((int) j);
            if (c7013q42 != null && (c6477o42 = c7013q42.a) != null) {
                V9.q();
                ViewTranslationRequest.Builder builderJ = V9.j(viewOnAttachStateChangeListenerC1457Oa.O.getAutofillId(), c6477o42.g);
                List list = (List) Mh3.c(c6477o42.d, C7548s42.u);
                if (list != null && (strF = Jh3.f(list, "\n", null, 62)) != null) {
                    builderJ.setValue("android:text", TranslationRequestValue.forText(new C0950Jd(6, strF, null)));
                    consumer.accept(builderJ.build());
                }
            }
        }
    }

    public final void c(ViewOnAttachStateChangeListenerC1457Oa viewOnAttachStateChangeListenerC1457Oa, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (AbstractC2894ag3.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(viewOnAttachStateChangeListenerC1457Oa, longSparseArray);
        } else {
            viewOnAttachStateChangeListenerC1457Oa.O.post(new M7(1, viewOnAttachStateChangeListenerC1457Oa, longSparseArray));
        }
    }
}
