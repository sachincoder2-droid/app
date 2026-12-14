package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.getmaya.android.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class WC extends AbstractC6099mf1 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public final Context P;
    public final int Q;
    public final int R;
    public final int S;
    public final boolean T;
    public final Handler U;
    public View c0;
    public View d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public int i0;
    public boolean k0;
    public InterfaceC9046xf1 l0;
    public ViewTreeObserver m0;
    public PopupWindow.OnDismissListener n0;
    public boolean o0;
    public final ArrayList V = new ArrayList();
    public final ArrayList W = new ArrayList();
    public final TC X = new TC(this, 0);
    public final ViewOnAttachStateChangeListenerC7679sa Y = new ViewOnAttachStateChangeListenerC7679sa(this, 1);
    public final LW1 Z = new LW1(this, 15);
    public int a0 = 0;
    public int b0 = 0;
    public boolean j0 = false;

    public WC(Context context, View view, int i, int i2, boolean z) {
        this.P = context;
        this.c0 = view;
        this.R = i;
        this.S = i2;
        this.T = z;
        Field field = EL2.a;
        this.e0 = view.getLayoutDirection() == 1 ? 0 : 1;
        Resources resources = context.getResources();
        this.Q = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.U = new Handler();
    }

    @Override // defpackage.InterfaceC8218ua2
    public final void a() {
        if (k()) {
            return;
        }
        ArrayList arrayList = this.V;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((MenuC3957ef1) it.next());
        }
        arrayList.clear();
        View view = this.c0;
        this.d0 = view;
        if (view != null) {
            boolean z = this.m0 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.m0 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.X);
            }
            this.d0.addOnAttachStateChangeListener(this.Y);
        }
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void c(InterfaceC9046xf1 interfaceC9046xf1) {
        this.l0 = interfaceC9046xf1;
    }

    @Override // defpackage.InterfaceC8218ua2
    public final void dismiss() {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        if (size > 0) {
            VC[] vcArr = (VC[]) arrayList.toArray(new VC[size]);
            for (int i = size - 1; i >= 0; i--) {
                VC vc = vcArr[i];
                if (vc.a.j0.isShowing()) {
                    vc.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void e() {
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((VC) it.next()).a.Q.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C2887af1) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.InterfaceC8218ua2
    public final ListView f() {
        ArrayList arrayList = this.W;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((VC) AbstractC1329Mu.d(arrayList, 1)).a.Q;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void g(MenuC3957ef1 menuC3957ef1, boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC3957ef1 == ((VC) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((VC) arrayList.get(i2)).b.c(false);
        }
        VC vc = (VC) arrayList.remove(i);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = vc.b.r;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC9314yf1 interfaceC9314yf1 = (InterfaceC9314yf1) weakReference.get();
            if (interfaceC9314yf1 == null || interfaceC9314yf1 == this) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        boolean z2 = this.o0;
        C8242uf1 c8242uf1 = vc.a;
        if (z2) {
            AbstractC7171qf1.b(c8242uf1.j0, null);
            c8242uf1.j0.setAnimationStyle(0);
        }
        c8242uf1.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.e0 = ((VC) arrayList.get(size2 - 1)).c;
        } else {
            View view = this.c0;
            Field field = EL2.a;
            this.e0 = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((VC) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC9046xf1 interfaceC9046xf1 = this.l0;
        if (interfaceC9046xf1 != null) {
            interfaceC9046xf1.g(menuC3957ef1, true);
        }
        ViewTreeObserver viewTreeObserver = this.m0;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.m0.removeGlobalOnLayoutListener(this.X);
            }
            this.m0 = null;
        }
        this.d0.removeOnAttachStateChangeListener(this.Y);
        this.n0.onDismiss();
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean i(SubMenuC3463co2 subMenuC3463co2) {
        for (VC vc : this.W) {
            if (subMenuC3463co2 == vc.b) {
                vc.a.Q.requestFocus();
                return true;
            }
        }
        if (!subMenuC3463co2.hasVisibleItems()) {
            return false;
        }
        l(subMenuC3463co2);
        InterfaceC9046xf1 interfaceC9046xf1 = this.l0;
        if (interfaceC9046xf1 != null) {
            interfaceC9046xf1.z(subMenuC3463co2);
        }
        return true;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean j() {
        return false;
    }

    @Override // defpackage.InterfaceC8218ua2
    public final boolean k() {
        ArrayList arrayList = this.W;
        return arrayList.size() > 0 && ((VC) arrayList.get(0)).a.j0.isShowing();
    }

    @Override // defpackage.AbstractC6099mf1
    public final void l(MenuC3957ef1 menuC3957ef1) {
        menuC3957ef1.b(this, this.P);
        if (k()) {
            v(menuC3957ef1);
        } else {
            this.V.add(menuC3957ef1);
        }
    }

    @Override // defpackage.AbstractC6099mf1
    public final void n(View view) {
        if (this.c0 != view) {
            this.c0 = view;
            int i = this.a0;
            Field field = EL2.a;
            this.b0 = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.AbstractC6099mf1
    public final void o(boolean z) {
        this.j0 = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        VC vc;
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                vc = null;
                break;
            }
            vc = (VC) arrayList.get(i);
            if (!vc.a.j0.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (vc != null) {
            vc.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void p(int i) {
        if (this.a0 != i) {
            this.a0 = i;
            View view = this.c0;
            Field field = EL2.a;
            this.b0 = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.AbstractC6099mf1
    public final void q(int i) {
        this.f0 = true;
        this.h0 = i;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.n0 = onDismissListener;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void s(boolean z) {
        this.k0 = z;
    }

    @Override // defpackage.AbstractC6099mf1
    public final void t(int i) {
        this.g0 = true;
        this.i0 = i;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:63:0x014b  */
    /* JADX WARN: Code duplicated, block: B:64:0x014d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0155  */
    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    /* JADX WARN: Code duplicated, block: B:72:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0165  */
    /* JADX WARN: Code duplicated, block: B:75:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x016e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0173  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:81:0x0185  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0198  */
    /* JADX WARN: Code duplicated, block: B:88:0x019e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void v(MenuC3957ef1 menuC3957ef1) {
        VC vc;
        View childAt;
        Rect rect;
        Rect rect2;
        int i;
        C6901pf c6901pf;
        C7974tf1 c7974tf1;
        int[] iArr;
        Rect rect3;
        int i2;
        boolean z;
        Method method;
        MenuItem item;
        C2887af1 c2887af1;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.P;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C2887af1 c2887af2 = new C2887af1(menuC3957ef1, layoutInflaterFrom, this.T, R.layout.abc_cascading_menu_item_layout);
        if (!k() && this.j0) {
            c2887af2.Q = true;
        } else if (k()) {
            c2887af2.Q = AbstractC6099mf1.u(menuC3957ef1);
        }
        int iM = AbstractC6099mf1.m(c2887af2, context, this.Q);
        C8242uf1 c8242uf1 = new C8242uf1(context, this.R, this.S);
        c8242uf1.m0 = this.Z;
        c8242uf1.a0 = this;
        c8242uf1.j0.setOnDismissListener(this);
        c8242uf1.Z = this.c0;
        c8242uf1.X = this.b0;
        c8242uf1.i0 = true;
        c8242uf1.j0.setFocusable(true);
        c8242uf1.j0.setInputMethodMode(2);
        c8242uf1.b(c2887af2);
        Drawable background = c8242uf1.j0.getBackground();
        if (background != null) {
            Rect rect4 = c8242uf1.g0;
            background.getPadding(rect4);
            c8242uf1.R = rect4.left + rect4.right + iM;
        } else {
            c8242uf1.R = iM;
        }
        c8242uf1.X = this.b0;
        ArrayList arrayList = this.W;
        if (arrayList.size() > 0) {
            vc = (VC) AbstractC1329Mu.d(arrayList, 1);
            MenuC3957ef1 menuC3957ef2 = vc.b;
            int size = menuC3957ef2.f.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    item = null;
                    break;
                }
                item = menuC3957ef2.getItem(i3);
                if (item.hasSubMenu() && menuC3957ef1 == item.getSubMenu()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (item != null) {
                C7974tf1 c7974tf2 = vc.a.Q;
                ListAdapter adapter = c7974tf2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c2887af1 = (C2887af1) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c2887af1 = (C2887af1) adapter;
                    headersCount = 0;
                }
                int count = c2887af1.getCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= count) {
                        i4 = -1;
                        break;
                    } else if (item == c2887af1.getItem(i4)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                childAt = (i4 != -1 && (firstVisiblePosition = (i4 + headersCount) - c7974tf2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c7974tf2.getChildCount()) ? c7974tf2.getChildAt(firstVisiblePosition) : null;
            }
            if (childAt != null) {
                i = Build.VERSION.SDK_INT;
                c6901pf = c8242uf1.j0;
                if (i <= 28) {
                    method = C8242uf1.n0;
                    if (method != null) {
                        try {
                            method.invoke(c6901pf, Boolean.FALSE);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    AbstractC7438rf1.a(c6901pf, false);
                }
                AbstractC7171qf1.a(c8242uf1.j0, null);
                c7974tf1 = ((VC) arrayList.get(arrayList.size() - 1)).a.Q;
                iArr = new int[2];
                c7974tf1.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.d0.getWindowVisibleDisplayFrame(rect3);
                if (this.e0 == 1) {
                    if (c7974tf1.getWidth() + iArr[0] + iM > rect3.right) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                } else if (iArr[0] - iM < 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.e0 = i2;
                c8242uf1.Z = childAt;
                if ((this.b0 & 5) == 5) {
                    if (!z) {
                        iM = 0 - childAt.getWidth();
                    }
                } else if (z) {
                    iM = childAt.getWidth();
                } else {
                    iM = 0 - iM;
                }
                c8242uf1.S = iM;
                c8242uf1.W = true;
                c8242uf1.V = true;
                c8242uf1.T = 0;
                c8242uf1.U = true;
            } else {
                if (this.f0) {
                    c8242uf1.S = this.h0;
                }
                if (this.g0) {
                    c8242uf1.T = this.i0;
                    c8242uf1.U = true;
                }
                rect = this.O;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                c8242uf1.h0 = rect2;
            }
            arrayList.add(new VC(c8242uf1, menuC3957ef1, this.e0));
            c8242uf1.a();
            C7974tf1 c7974tf3 = c8242uf1.Q;
            c7974tf3.setOnKeyListener(this);
            if (vc == null || !this.k0 || menuC3957ef1.l == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c7974tf3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(menuC3957ef1.l);
            c7974tf3.addHeaderView(frameLayout, null, false);
            c8242uf1.a();
            return;
        }
        vc = null;
        if (childAt != null) {
            i = Build.VERSION.SDK_INT;
            c6901pf = c8242uf1.j0;
            if (i <= 28) {
                method = C8242uf1.n0;
                if (method != null) {
                    method.invoke(c6901pf, Boolean.FALSE);
                }
            } else {
                AbstractC7438rf1.a(c6901pf, false);
            }
            AbstractC7171qf1.a(c8242uf1.j0, null);
            c7974tf1 = ((VC) arrayList.get(arrayList.size() - 1)).a.Q;
            iArr = new int[2];
            c7974tf1.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.d0.getWindowVisibleDisplayFrame(rect3);
            if (this.e0 == 1) {
                if (c7974tf1.getWidth() + iArr[0] + iM > rect3.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            this.e0 = i2;
            c8242uf1.Z = childAt;
            if ((this.b0 & 5) == 5) {
                if (!z) {
                    iM = 0 - childAt.getWidth();
                }
            } else if (z) {
                iM = childAt.getWidth();
            } else {
                iM = 0 - iM;
            }
            c8242uf1.S = iM;
            c8242uf1.W = true;
            c8242uf1.V = true;
            c8242uf1.T = 0;
            c8242uf1.U = true;
        } else {
            if (this.f0) {
                c8242uf1.S = this.h0;
            }
            if (this.g0) {
                c8242uf1.T = this.i0;
                c8242uf1.U = true;
            }
            rect = this.O;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            c8242uf1.h0 = rect2;
        }
        arrayList.add(new VC(c8242uf1, menuC3957ef1, this.e0));
        c8242uf1.a();
        C7974tf1 c7974tf4 = c8242uf1.Q;
        c7974tf4.setOnKeyListener(this);
        if (vc == null) {
        }
    }
}
