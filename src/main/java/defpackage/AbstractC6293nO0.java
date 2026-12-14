package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: nO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6293nO0 implements InterfaceC8218ua2 {
    public static final Method k0;
    public static final Method l0;
    public final Context O;
    public ListAdapter P;
    public C7974tf1 Q;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public LV Y;
    public View Z;
    public AdapterView.OnItemClickListener a0;
    public final Handler f0;
    public Rect h0;
    public boolean i0;
    public final C6901pf j0;
    public int R = -2;
    public int X = 0;
    public final RunnableC5489kO0 b0 = new RunnableC5489kO0(this, 1);
    public final ViewOnTouchListenerC6025mO0 c0 = new ViewOnTouchListenerC6025mO0(this);
    public final C5757lO0 d0 = new C5757lO0(this);
    public final RunnableC5489kO0 e0 = new RunnableC5489kO0(this, 0);
    public final Rect g0 = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                k0 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                l0 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public AbstractC6293nO0(Context context, int i, int i2) {
        int resourceId;
        this.O = context;
        this.f0 = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, JN1.k, i, i2);
        this.S = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.T = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.U = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C6901pf c6901pf = new C6901pf(context, null, i, i2);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, JN1.o, i, i2);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            LJ1.c(c6901pf, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c6901pf.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : Va3.c(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.j0 = c6901pf;
        c6901pf.setInputMethodMode(1);
    }

    @Override // defpackage.InterfaceC8218ua2
    public final void a() {
        int i;
        int iMakeMeasureSpec;
        C7974tf1 c7974tf1;
        int i2 = 0;
        C7974tf1 c7974tf2 = this.Q;
        C6901pf c6901pf = this.j0;
        Context context = this.O;
        if (c7974tf2 == null) {
            C7974tf1 c7974tf3 = new C7974tf1(context, !this.i0);
            c7974tf3.setHoverListener((C8242uf1) this);
            this.Q = c7974tf3;
            c7974tf3.setAdapter(this.P);
            this.Q.setOnItemClickListener(this.a0);
            this.Q.setFocusable(true);
            this.Q.setFocusableInTouchMode(true);
            this.Q.setOnItemSelectedListener(new C4687hO0(this, i2));
            this.Q.setOnScrollListener(this.d0);
            c6901pf.setContentView(this.Q);
        }
        Drawable background = c6901pf.getBackground();
        Rect rect = this.g0;
        if (background != null) {
            background.getPadding(rect);
            int i3 = rect.top;
            i = rect.bottom + i3;
            if (!this.U) {
                this.T = -i3;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = AbstractC4955iO0.a(c6901pf, this.Z, this.T, c6901pf.getInputMethodMode() == 2);
        int i4 = this.R;
        if (i4 != -2) {
            iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
        }
        int iA2 = this.Q.a(iMakeMeasureSpec, iA);
        int paddingBottom = iA2 + (iA2 > 0 ? this.Q.getPaddingBottom() + this.Q.getPaddingTop() + i : 0);
        this.j0.getInputMethodMode();
        LJ1.d(c6901pf, 1002);
        if (c6901pf.isShowing()) {
            View view = this.Z;
            Field field = EL2.a;
            if (view.isAttachedToWindow()) {
                int width = this.R;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.Z.getWidth();
                }
                c6901pf.setOutsideTouchable(true);
                c6901pf.update(this.Z, this.S, this.T, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.R;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.Z.getWidth();
        }
        c6901pf.setWidth(width2);
        c6901pf.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = k0;
            if (method != null) {
                try {
                    method.invoke(c6901pf, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        } else {
            AbstractC5221jO0.b(c6901pf, true);
        }
        c6901pf.setOutsideTouchable(true);
        c6901pf.setTouchInterceptor(this.c0);
        if (this.W) {
            LJ1.c(c6901pf, this.V);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = l0;
            if (method2 != null) {
                try {
                    method2.invoke(c6901pf, this.h0);
                } catch (Exception unused2) {
                }
            }
        } else {
            AbstractC5221jO0.a(c6901pf, this.h0);
        }
        c6901pf.showAsDropDown(this.Z, this.S, this.T, this.X);
        this.Q.setSelection(-1);
        if ((!this.i0 || this.Q.isInTouchMode()) && (c7974tf1 = this.Q) != null) {
            c7974tf1.setListSelectionHidden(true);
            c7974tf1.requestLayout();
        }
        if (this.i0) {
            return;
        }
        this.f0.post(this.e0);
    }

    public final void b(ListAdapter listAdapter) {
        LV lv = this.Y;
        if (lv == null) {
            this.Y = new LV(this, 1);
        } else {
            ListAdapter listAdapter2 = this.P;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(lv);
            }
        }
        this.P = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.Y);
        }
        C7974tf1 c7974tf1 = this.Q;
        if (c7974tf1 != null) {
            c7974tf1.setAdapter(this.P);
        }
    }

    @Override // defpackage.InterfaceC8218ua2
    public final void dismiss() {
        C6901pf c6901pf = this.j0;
        c6901pf.dismiss();
        c6901pf.setContentView(null);
        this.Q = null;
        this.f0.removeCallbacks(this.b0);
    }

    @Override // defpackage.InterfaceC8218ua2
    public final ListView f() {
        return this.Q;
    }

    @Override // defpackage.InterfaceC8218ua2
    public final boolean k() {
        return this.j0.isShowing();
    }
}
