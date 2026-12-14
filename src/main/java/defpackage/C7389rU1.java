package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.getmaya.android.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: rU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7389rU1 {
    public static C7389rU1 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public C4561gv1 e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final C7122qU1 h = new C7122qU1(6);

    public static synchronized C7389rU1 c() {
        try {
            if (g == null) {
                g = new C7389rU1();
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static synchronized PorterDuffColorFilter g(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        C7122qU1 c7122qU1 = h;
        c7122qU1.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) c7122qU1.a(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final synchronized void a(Context context, long j, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                C9252yR0 c9252yR0 = (C9252yR0) this.b.get(context);
                if (c9252yR0 == null) {
                    c9252yR0 = new C9252yR0((Object) null);
                    this.b.put(context, c9252yR0);
                }
                c9252yR0.c(j, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable b(Context context, int i) {
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableD = d(j, context);
        if (drawableD != null) {
            return drawableD;
        }
        LayerDrawable layerDrawableL = null;
        if (this.e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableL = new LayerDrawable(new Drawable[]{e(context, R.drawable.abc_cab_background_internal_bg), e(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawableL = C4561gv1.l(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableL = C4561gv1.l(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawableL = C4561gv1.l(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableL != null) {
            layerDrawableL.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, j, layerDrawableL);
        }
        return layerDrawableL;
    }

    public final synchronized Drawable d(long j, Context context) {
        Object obj;
        C9252yR0 c9252yR0 = (C9252yR0) this.b.get(context);
        if (c9252yR0 == null) {
            return null;
        }
        int iP = AbstractC6190n03.p(c9252yR0.P, c9252yR0.R, j);
        if (iP < 0 || (obj = c9252yR0.Q[iP]) == Y43.a) {
            obj = null;
        }
        WeakReference weakReference = (WeakReference) obj;
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c9252yR0.d(j);
        }
        return null;
    }

    public final synchronized Drawable e(Context context, int i) {
        return f(context, i);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c9 A[Catch: all -> 0x00d2, TryCatch #0 {, blocks: (B:3:0x0001, B:12:0x0026, B:14:0x002c, B:16:0x0032, B:18:0x0038, B:25:0x0050, B:23:0x004c, B:26:0x0055, B:30:0x006c, B:37:0x00a2, B:38:0x00c9, B:40:0x00ce, B:6:0x0006, B:8:0x0012, B:10:0x0016, B:47:0x00d7, B:48:0x00e0), top: B:51:0x0001 }] */
    public final synchronized Drawable f(Context context, int i) {
        Drawable drawableB;
        if (!this.d) {
            this.d = true;
            Drawable drawableE = e(context, R.drawable.abc_vector_test);
            if (drawableE == null || (!(drawableE instanceof WJ2) && !"android.graphics.drawable.VectorDrawable".equals(drawableE.getClass().getName()))) {
                this.d = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        drawableB = b(context, i);
        if (drawableB == null) {
            drawableB = IT.b(context, i);
        }
        if (drawableB != null) {
            ColorStateList colorStateListH = h(context, i);
            if (colorStateListH != null) {
                int[] iArr = AbstractC4596h30.a;
                drawableB = drawableB.mutate();
                AbstractC4328g30.h(drawableB, colorStateListH);
                PorterDuff.Mode mode = null;
                if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                    mode = PorterDuff.Mode.MULTIPLY;
                }
                if (mode != null) {
                    AbstractC4328g30.i(drawableB, mode);
                }
            } else if (this.e == null) {
                i(context, i, drawableB);
            } else if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawableB;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = AbstractC5707lB2.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C5829lf.b;
                C4561gv1.t(drawableFindDrawableByLayerId, iC);
                C4561gv1.t(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC5707lB2.c(context, R.attr.colorControlNormal));
                C4561gv1.t(layerDrawable.findDrawableByLayerId(android.R.id.progress), AbstractC5707lB2.c(context, R.attr.colorControlActivated));
            } else if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawableB;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = AbstractC5707lB2.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C5829lf.b;
                C4561gv1.t(drawableFindDrawableByLayerId2, iB);
                C4561gv1.t(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC5707lB2.c(context, R.attr.colorControlActivated));
                C4561gv1.t(layerDrawable2.findDrawableByLayerId(android.R.id.progress), AbstractC5707lB2.c(context, R.attr.colorControlActivated));
            } else {
                i(context, i, drawableB);
            }
        }
        if (drawableB != null) {
            AbstractC4596h30.a(drawableB);
        }
        return drawableB;
    }

    public final synchronized ColorStateList h(Context context, int i) {
        ColorStateList colorStateList;
        C8263uj2 c8263uj2;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListN = null;
        colorStateList = (weakHashMap == null || (c8263uj2 = (C8263uj2) weakHashMap.get(context)) == null) ? null : (ColorStateList) c8263uj2.d(i);
        if (colorStateList == null) {
            C4561gv1 c4561gv1 = this.e;
            if (c4561gv1 != null) {
                colorStateListN = c4561gv1.n(context, i);
            }
            if (colorStateListN != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap();
                }
                C8263uj2 c8263uj3 = (C8263uj2) this.a.get(context);
                if (c8263uj3 == null) {
                    c8263uj3 = new C8263uj2();
                    this.a.put(context, c8263uj3);
                }
                c8263uj3.a(i, colorStateListN);
            }
            colorStateList = colorStateListN;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    public final boolean i(Context context, int i, Drawable drawable) {
        int i2;
        boolean z;
        int iRound;
        Drawable drawableMutate;
        int iC;
        C4561gv1 c4561gv1 = this.e;
        if (c4561gv1 == null) {
            return false;
        }
        PorterDuff.Mode mode = C5829lf.b;
        if (C4561gv1.e(i, (int[]) c4561gv1.a)) {
            i2 = R.attr.colorControlNormal;
        } else if (C4561gv1.e(i, (int[]) c4561gv1.c)) {
            i2 = R.attr.colorControlActivated;
        } else {
            if (!C4561gv1.e(i, (int[]) c4561gv1.d)) {
                if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                    z = true;
                    iRound = Math.round(40.8f);
                    i2 = 16842800;
                } else {
                    if (i != R.drawable.abc_dialog_material_background) {
                        i2 = 0;
                        z = false;
                    }
                    iRound = -1;
                }
                if (z) {
                    return false;
                }
                int[] iArr = AbstractC4596h30.a;
                drawableMutate = drawable.mutate();
                iC = AbstractC5707lB2.c(context, i2);
                synchronized (C5829lf.class) {
                    PorterDuffColorFilter porterDuffColorFilterG = g(iC, mode);
                }
                drawableMutate.setColorFilter(porterDuffColorFilterG);
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            mode = PorterDuff.Mode.MULTIPLY;
            i2 = 16842801;
        }
        z = true;
        iRound = -1;
        if (z) {
            return false;
        }
        int[] iArr2 = AbstractC4596h30.a;
        drawableMutate = drawable.mutate();
        iC = AbstractC5707lB2.c(context, i2);
        synchronized (C5829lf.class) {
            PorterDuffColorFilter porterDuffColorFilterG2 = g(iC, mode);
            drawableMutate.setColorFilter(porterDuffColorFilterG2);
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }
    }
}
