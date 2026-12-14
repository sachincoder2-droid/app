package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: renamed from: Aq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0068Aq1 {
    public final Runnable a;
    public final C8791wi b = new C8791wi();
    public AbstractC7754sq1 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public C0068Aq1(Runnable runnable) {
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.d = i >= 34 ? C9094xq1.a.a(new C8022tq1(this, 0), new C8022tq1(this, 1), new C8290uq1(this, 0), new C8290uq1(this, 1)) : C8558vq1.a.a(new C8290uq1(this, 2));
        }
    }

    public final void a(InterfaceC6289nN0 interfaceC6289nN0, AbstractC7754sq1 abstractC7754sq1) {
        C6825pN0 c6825pN0F = interfaceC6289nN0.f();
        if (c6825pN0F.d == EnumC3344cN0.O) {
            return;
        }
        abstractC7754sq1.b.add(new C9362yq1(this, c6825pN0F, abstractC7754sq1));
        f();
        abstractC7754sq1.c = new C3395ca(0, this, C0068Aq1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 7);
    }

    public final C9630zq1 b(AbstractC7754sq1 abstractC7754sq1) {
        this.b.h(abstractC7754sq1);
        C9630zq1 c9630zq1 = new C9630zq1(this, abstractC7754sq1);
        abstractC7754sq1.b.add(c9630zq1);
        f();
        abstractC7754sq1.c = new C3395ca(0, this, C0068Aq1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 8);
        return c9630zq1;
    }

    public final void c() {
        Object objPrevious;
        if (this.c == null) {
            C8791wi c8791wi = this.b;
            ListIterator<E> listIterator = c8791wi.listIterator(c8791wi.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((AbstractC7754sq1) objPrevious).a);
        }
        this.c = null;
    }

    public final void d() {
        Object objPrevious;
        AbstractC7754sq1 abstractC7754sq1 = this.c;
        if (abstractC7754sq1 == null) {
            C8791wi c8791wi = this.b;
            ListIterator<E> listIterator = c8791wi.listIterator(c8791wi.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((AbstractC7754sq1) objPrevious).a);
            abstractC7754sq1 = (AbstractC7754sq1) objPrevious;
        }
        this.c = null;
        if (abstractC7754sq1 != null) {
            abstractC7754sq1.a();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        OnBackInvokedCallback onBackInvokedCallback = this.d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        C8558vq1 c8558vq1 = C8558vq1.a;
        if (z && !this.f) {
            c8558vq1.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            c8558vq1.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void f() {
        boolean z = this.g;
        C8791wi c8791wi = this.b;
        boolean z2 = false;
        if (!(c8791wi instanceof Collection) || !c8791wi.isEmpty()) {
            Iterator it = c8791wi.iterator();
            while (it.hasNext()) {
                if (((AbstractC7754sq1) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        e(z2);
    }
}
