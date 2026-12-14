package defpackage;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.getmaya.android.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: zN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC9503zN extends Activity implements InterfaceC4413gM2, InterfaceC2350Wp0, YX1, InterfaceC0172Bq1, R2, InterfaceC6289nN0 {
    public static final /* synthetic */ int h0 = 0;
    public final C6825pN0 O = new C6825pN0(this);
    public final HT P;
    public final LS1 Q;
    public final C7416rb R;
    public C4145fM2 S;
    public final ViewTreeObserverOnDrawListenerC8699wN T;
    public final C3208br2 U;
    public final AtomicInteger V;
    public final C8967xN W;
    public final CopyOnWriteArrayList X;
    public final CopyOnWriteArrayList Y;
    public final CopyOnWriteArrayList Z;
    public final CopyOnWriteArrayList a0;
    public final CopyOnWriteArrayList b0;
    public final CopyOnWriteArrayList c0;
    public boolean d0;
    public boolean e0;
    public final C3208br2 f0;
    public final C3208br2 g0;

    public AbstractActivityC9503zN() {
        HT ht = new HT();
        this.P = ht;
        this.Q = new LS1(28);
        C7416rb c7416rb = new C7416rb(this);
        this.R = c7416rb;
        this.T = new ViewTreeObserverOnDrawListenerC8699wN(this);
        this.U = new C3208br2(new C9235yN(this, 2));
        this.V = new AtomicInteger();
        this.W = new C8967xN(this);
        this.X = new CopyOnWriteArrayList();
        this.Y = new CopyOnWriteArrayList();
        this.Z = new CopyOnWriteArrayList();
        this.a0 = new CopyOnWriteArrayList();
        this.b0 = new CopyOnWriteArrayList();
        this.c0 = new CopyOnWriteArrayList();
        C6825pN0 c6825pN0 = this.O;
        if (c6825pN0 == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.".toString());
        }
        final int i = 0;
        c6825pN0.a(new InterfaceC5485kN0(this) { // from class: rN
            public final /* synthetic */ AbstractActivityC9503zN P;

            {
                this.P = this;
            }

            @Override // defpackage.InterfaceC5485kN0
            public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
                Window window;
                View viewPeekDecorView;
                switch (i) {
                    case 0:
                        if (enumC3077bN0 == EnumC3077bN0.ON_STOP && (window = this.P.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        AbstractActivityC9503zN abstractActivityC9503zN = this.P;
                        if (enumC3077bN0 == EnumC3077bN0.ON_DESTROY) {
                            abstractActivityC9503zN.P.b = null;
                            if (!abstractActivityC9503zN.isChangingConfigurations()) {
                                abstractActivityC9503zN.e().a();
                            }
                            ViewTreeObserverOnDrawListenerC8699wN viewTreeObserverOnDrawListenerC8699wN = abstractActivityC9503zN.T;
                            AbstractActivityC9503zN abstractActivityC9503zN2 = viewTreeObserverOnDrawListenerC8699wN.R;
                            abstractActivityC9503zN2.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC8699wN);
                            abstractActivityC9503zN2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC8699wN);
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        this.O.a(new InterfaceC5485kN0(this) { // from class: rN
            public final /* synthetic */ AbstractActivityC9503zN P;

            {
                this.P = this;
            }

            @Override // defpackage.InterfaceC5485kN0
            public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
                Window window;
                View viewPeekDecorView;
                switch (i2) {
                    case 0:
                        if (enumC3077bN0 == EnumC3077bN0.ON_STOP && (window = this.P.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        AbstractActivityC9503zN abstractActivityC9503zN = this.P;
                        if (enumC3077bN0 == EnumC3077bN0.ON_DESTROY) {
                            abstractActivityC9503zN.P.b = null;
                            if (!abstractActivityC9503zN.isChangingConfigurations()) {
                                abstractActivityC9503zN.e().a();
                            }
                            ViewTreeObserverOnDrawListenerC8699wN viewTreeObserverOnDrawListenerC8699wN = abstractActivityC9503zN.T;
                            AbstractActivityC9503zN abstractActivityC9503zN2 = viewTreeObserverOnDrawListenerC8699wN.R;
                            abstractActivityC9503zN2.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC8699wN);
                            abstractActivityC9503zN2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC8699wN);
                        }
                        break;
                }
            }
        });
        this.O.a(new C6030mP1(this, 1));
        c7416rb.v();
        AbstractC6756p63.c(this);
        ((U70) c7416rb.R).e("android:support:activity-result", new C7627sN(this, 0));
        C7895tN c7895tN = new C7895tN(this);
        if (((Context) ht.b) != null) {
            c7895tN.a();
        }
        ((CopyOnWriteArraySet) ht.a).add(c7895tN);
        this.f0 = new C3208br2(new C9235yN(this, 0));
        this.g0 = new C3208br2(new C9235yN(this, 3));
    }

    @Override // defpackage.InterfaceC0172Bq1
    public final C0068Aq1 a() {
        return (C0068Aq1) this.g0.getValue();
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.T.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.YX1
    public final U70 b() {
        return (U70) this.R.R;
    }

    @Override // defpackage.InterfaceC2350Wp0
    public final InterfaceC3610dM2 c() {
        return (InterfaceC3610dM2) this.f0.getValue();
    }

    @Override // defpackage.InterfaceC2350Wp0
    public final P63 d() {
        C1184Lj1 c1184Lj1 = new C1184Lj1();
        if (getApplication() != null) {
            c1184Lj1.C(C3342cM2.d, getApplication());
        }
        c1184Lj1.C(AbstractC6756p63.a, this);
        c1184Lj1.C(AbstractC6756p63.b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            c1184Lj1.C(AbstractC6756p63.c, extras);
        }
        return c1184Lj1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zBooleanValue;
        if (AbstractC9589zg3.b(getWindow().getDecorView(), keyEvent)) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return super.dispatchKeyEvent(keyEvent);
        }
        onUserInteraction();
        Window window = getWindow();
        boolean z = false;
        if (window.hasFeature(8)) {
            ActionBar actionBar = getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                if (!AbstractC9589zg3.a) {
                    try {
                        AbstractC9589zg3.b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                    } catch (NoSuchMethodException unused) {
                    }
                    AbstractC9589zg3.a = true;
                }
                Method method = AbstractC9589zg3.b;
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(actionBar, keyEvent);
                        if (objInvoke == null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        Field field = EL2.a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = DL2.d;
            DL2 dl2 = (DL2) decorView.getTag(R.id.tag_unhandled_key_event_manager);
            if (dl2 == null) {
                dl2 = new DL2();
                dl2.a = null;
                dl2.b = null;
                dl2.c = null;
                decorView.setTag(R.id.tag_unhandled_key_event_manager, dl2);
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = dl2.a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = DL2.d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        try {
                            if (dl2.a == null) {
                                dl2.a = new WeakHashMap();
                            }
                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                ArrayList arrayList3 = DL2.d;
                                View view = (View) ((WeakReference) arrayList3.get(size)).get();
                                if (view == null) {
                                    arrayList3.remove(size);
                                } else {
                                    dl2.a.put(view, Boolean.TRUE);
                                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        dl2.a.put((View) parent, Boolean.TRUE);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            View viewA = dl2.a(decorView);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                    if (dl2.b == null) {
                        dl2.b = new SparseArray();
                    }
                    dl2.b.put(keyCode, new WeakReference(viewA));
                }
            }
            if (viewA != null) {
                z = true;
            }
        }
        if (z) {
            return true;
        }
        return keyEvent.dispatch(this, decorView != null ? decorView.getKeyDispatcherState() : null, this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (AbstractC9589zg3.b(getWindow().getDecorView(), keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // defpackage.InterfaceC4413gM2
    public final C4145fM2 e() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.".toString());
        }
        if (this.S == null) {
            C8431vN c8431vN = (C8431vN) getLastNonConfigurationInstance();
            if (c8431vN != null) {
                this.S = c8431vN.a;
            }
            if (this.S == null) {
                this.S = new C4145fM2();
            }
        }
        return this.S;
    }

    @Override // defpackage.InterfaceC6289nN0
    public final C6825pN0 f() {
        return this.O;
    }

    public final void h() {
        AbstractC8244uf3.d(getWindow().getDecorView(), this);
        AbstractC9048xf3.i(getWindow().getDecorView(), this);
        AbstractC8780wf3.c(getWindow().getDecorView(), this);
        getWindow().getDecorView().setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        getWindow().getDecorView().setTag(R.id.report_drawn, this);
    }

    public final void i(Bundle bundle) {
        super.onCreate(bundle);
        int i = FragmentC8457vT1.P;
        Bg3.c(this);
    }

    public final void j(Bundle bundle) {
        this.O.g(EnumC3344cN0.Q);
        super.onSaveInstanceState(bundle);
    }

    public final N2 k(H2 h2, I2 i2) {
        String str = "activity_rq#" + this.V.getAndIncrement();
        C6825pN0 c6825pN0 = this.O;
        if (!(!c6825pN0.d.a(EnumC3344cN0.R))) {
            throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + c6825pN0.d + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        C8967xN c8967xN = this.W;
        c8967xN.c(str);
        LinkedHashMap linkedHashMap = c8967xN.c;
        M2 m2 = (M2) linkedHashMap.get(str);
        if (m2 == null) {
            m2 = new M2(c6825pN0);
        }
        M2 m3 = m2;
        K2 k2 = new K2(c8967xN, str, h2, i2, 0);
        m3.a.a(k2);
        m3.b.add(k2);
        linkedHashMap.put(str, m3);
        return new N2(c8967xN, str, i2, 0);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (this.W.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        a().d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.X.iterator();
        while (it.hasNext()) {
            ((InterfaceC7379rS) it.next()).a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.R.w(bundle);
        HT ht = this.P;
        ht.b = this;
        Iterator it = ((CopyOnWriteArraySet) ht.a).iterator();
        while (it.hasNext()) {
            ((C7895tN) it.next()).a();
        }
        i(bundle);
        int i = FragmentC8457vT1.P;
        Bg3.c(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.Q.O).iterator();
        if (!it.hasNext()) {
            return true;
        }
        AbstractC9355yo2.m(it.next());
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.Q.O).iterator();
        if (!it.hasNext()) {
            return false;
        }
        AbstractC9355yo2.m(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.d0) {
            return;
        }
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            ((InterfaceC7379rS) it.next()).a(new C8128uE0());
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.Z.iterator();
        while (it.hasNext()) {
            ((InterfaceC7379rS) it.next()).a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.Q.O).iterator();
        if (it.hasNext()) {
            AbstractC9355yo2.m(it.next());
            throw null;
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.e0) {
            return;
        }
        Iterator it = this.b0.iterator();
        while (it.hasNext()) {
            ((InterfaceC7379rS) it.next()).a(new UF0(6));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.Q.O).iterator();
        if (!it.hasNext()) {
            return true;
        }
        AbstractC9355yo2.m(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.W.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C8431vN c8431vN;
        C4145fM2 c4145fM2 = this.S;
        if (c4145fM2 == null && (c8431vN = (C8431vN) getLastNonConfigurationInstance()) != null) {
            c4145fM2 = c8431vN.a;
        }
        if (c4145fM2 == null) {
            return null;
        }
        C8431vN c8431vN2 = new C8431vN();
        c8431vN2.a = c4145fM2;
        return c8431vN2;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        C6825pN0 c6825pN0 = this.O;
        if (c6825pN0 instanceof C6825pN0) {
            c6825pN0.g(EnumC3344cN0.Q);
        }
        j(bundle);
        this.R.x(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.Y.iterator();
        while (it.hasNext()) {
            ((InterfaceC7379rS) it.next()).a(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.c0.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (Sb3.b()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            C9596zi0 c9596zi0 = (C9596zi0) this.U.getValue();
            synchronized (c9596zi0.a) {
                try {
                    c9596zi0.b = true;
                    Iterator it = c9596zi0.c.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC0035Ai0) it.next()).a();
                    }
                    c9596zi0.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        h();
        this.T.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        h();
        this.T.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.d0 = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.d0 = false;
            Iterator it = this.a0.iterator();
            while (it.hasNext()) {
                ((InterfaceC7379rS) it.next()).a(new C8128uE0());
            }
        } catch (Throwable th) {
            this.d0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.e0 = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.e0 = false;
            Iterator it = this.b0.iterator();
            while (it.hasNext()) {
                ((InterfaceC7379rS) it.next()).a(new UF0(6));
            }
        } catch (Throwable th) {
            this.e0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.T.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
