package defpackage;

import android.R;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: gv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4561gv1 {
    public static final C0715Gw0 g = new C0715Gw0(6);
    public static volatile C4561gv1 h;
    public Object a;
    public Object b = new Object();
    public Object c = new ConcurrentLinkedQueue();
    public Object d = new AtomicInteger(0);
    public Object e = new AtomicBoolean(false);
    public Object f;

    public C4561gv1(Context context) {
        this.a = new File(context.getFilesDir(), "ops_spool.jsonl");
        C7747so2 c7747so2B = F63.b();
        AbstractC5651l00.b.getClass();
        this.f = AbstractC8746wY2.d(AbstractC1743Qt1.b(c7747so2B, XG2.P.v0(1)));
    }

    public static void b(int i, Menu menu) {
        int i2;
        int iC = AbstractC0094Ax.C(i);
        int iC2 = AbstractC0094Ax.C(i);
        if (iC2 == 0) {
            i2 = R.string.copy;
        } else if (iC2 == 1) {
            i2 = R.string.paste;
        } else if (iC2 == 2) {
            i2 = R.string.cut;
        } else {
            if (iC2 != 3) {
                throw new C6288nN();
            }
            i2 = R.string.selectAll;
        }
        menu.add(0, iC, AbstractC0094Ax.C(i), i2).setShowAsAction(1);
    }

    public static void d(Menu menu, int i, InterfaceC0035Ai0 interfaceC0035Ai0) {
        if (interfaceC0035Ai0 != null && menu.findItem(AbstractC0094Ax.C(i)) == null) {
            b(i, menu);
        } else {
            if (interfaceC0035Ai0 != null || menu.findItem(AbstractC0094Ax.C(i)) == null) {
                return;
            }
            menu.removeItem(AbstractC0094Ax.C(i));
        }
    }

    public static boolean e(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList h(Context context, int i) {
        int iC = AbstractC5707lB2.c(context, com.getmaya.android.R.attr.colorControlHighlight);
        int iB = AbstractC5707lB2.b(context, com.getmaya.android.R.attr.colorButtonNormal);
        int[] iArr = AbstractC5707lB2.b;
        int[] iArr2 = AbstractC5707lB2.d;
        int iB2 = JM.b(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, AbstractC5707lB2.c, AbstractC5707lB2.f}, new int[]{iB, iB2, JM.b(iC, i), i});
    }

    public static LayerDrawable l(C7389rU1 c7389rU1, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableE = c7389rU1.e(context, com.getmaya.android.R.drawable.abc_star_black_48dp);
        Drawable drawableE2 = c7389rU1.e(context, com.getmaya.android.R.drawable.abc_star_half_black_48dp);
        if ((drawableE instanceof BitmapDrawable) && drawableE.getIntrinsicWidth() == dimensionPixelSize && drawableE.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableE;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableE.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableE.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableE2 instanceof BitmapDrawable) && drawableE2.getIntrinsicWidth() == dimensionPixelSize && drawableE2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableE2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableE2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableE2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static List r(C4561gv1 c4561gv1) {
        List list;
        synchronized (c4561gv1.b) {
            try {
                if (((File) c4561gv1.a).exists()) {
                    File file = (File) c4561gv1.a;
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), SD.a), 8192);
                    try {
                        List listN = Z42.n(Z42.m(Z42.f(new C2828aS(new C0554Fi(bufferedReader, 2)), C2683Zu1.R), 500));
                        AbstractC8254uh3.a(bufferedReader, null);
                        list = listN;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                } else {
                    list = Q50.O;
                }
            } catch (Exception unused) {
                list = Q50.O;
            }
        }
        return list;
    }

    public static void t(Drawable drawable, int i) {
        PorterDuffColorFilter porterDuffColorFilterG;
        PorterDuff.Mode mode = C5829lf.b;
        int[] iArr = AbstractC4596h30.a;
        Drawable drawableMutate = drawable.mutate();
        synchronized (C5829lf.class) {
            porterDuffColorFilterG = C7389rU1.g(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterG);
    }

    public void a(C3223bv1 c3223bv1) {
        String strH = Y83.h(c3223bv1);
        if (AbstractC8011tn2.o(strH)) {
            return;
        }
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        if (atomicInteger.get() >= 4000) {
            return;
        }
        ((ConcurrentLinkedQueue) this.c).add(strH);
        atomicInteger.incrementAndGet();
        i();
    }

    public void c(String str, String str2) {
        Map map = (Map) this.f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    public C1086Kl f() {
        String strJ = ((String) this.a) == null ? " transportName" : "";
        if (((C2737a60) this.c) == null) {
            strJ = strJ.concat(" encodedPayload");
        }
        if (((Long) this.d) == null) {
            strJ = AbstractC3708dj.j(strJ, " eventMillis");
        }
        if (((Long) this.e) == null) {
            strJ = AbstractC3708dj.j(strJ, " uptimeMillis");
        }
        if (((Map) this.f) == null) {
            strJ = AbstractC3708dj.j(strJ, " autoMetadata");
        }
        if (strJ.isEmpty()) {
            return new C1086Kl((String) this.a, (Integer) this.b, (C2737a60) this.c, ((Long) this.d).longValue(), ((Long) this.e).longValue(), (Map) this.f);
        }
        throw new IllegalStateException("Missing required properties:".concat(strJ));
    }

    public void g() {
        AbstractC3672db3.d();
        C8890x5 c8890x5 = (C8890x5) this.c;
        c8890x5.getClass();
        AbstractC3672db3.d();
        C0046Al c0046Al = (C0046Al) c8890x5.f;
        Objects.requireNonNull(c0046Al);
        C7937tX1 c7937tX1 = (C7937tX1) c8890x5.d;
        Objects.requireNonNull(c7937tX1);
        C0935Iz0 c0935Iz0 = c0046Al.b;
        Objects.requireNonNull(c0935Iz0);
        c0935Iz0.a();
        C0935Iz0 c0935Iz1 = c0046Al.b;
        Objects.requireNonNull(c0935Iz1);
        Z03.h(c0935Iz1.e).a(new RunnableC1963Sw1(c7937tX1, 26), AbstractC3162bg3.g());
        ((AW2) this.d).getClass();
        ((C7889tL1) this.e).getClass();
    }

    public void i() {
        if (((AtomicBoolean) this.e).compareAndSet(false, true)) {
            AbstractC5030if3.f((C3639dU) this.f, null, 0, new C4293fv1(this, null), 3);
        }
    }

    public void j(int i) {
        if (i <= 0) {
            return;
        }
        synchronized (this.b) {
            try {
                if (((File) this.a).exists()) {
                    ArrayList arrayListL = AbstractC3946ed0.l((File) this.a);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : arrayListL) {
                        String str = (String) obj;
                        if ((!AbstractC8011tn2.o(str)) && AbstractC3558d93.c(str)) {
                            arrayList.add(obj);
                        }
                    }
                    List listD = AbstractC6552oM.D(arrayList, i);
                    if (listD.isEmpty()) {
                        AbstractC3946ed0.q((File) this.a, "");
                    } else {
                        AbstractC3946ed0.q((File) this.a, AbstractC6552oM.Q(listD, "\n", null, "\n", null, 58));
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C8795wi3 k(C8795wi3 c8795wi3) {
        return c8795wi3.d(new ExecutorC6112mi(1), new O2(this, 14));
    }

    public ArrayList m() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        synchronized (this.b) {
            arrayList = new ArrayList();
            synchronized (this.b) {
                arrayList2 = new ArrayList((LinkedHashSet) this.c);
            }
            arrayList.addAll(arrayList2);
            synchronized (this.b) {
                arrayList3 = new ArrayList((LinkedHashSet) this.e);
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    public ColorStateList n(Context context, int i) {
        if (i == com.getmaya.android.R.drawable.abc_edit_text_material) {
            return Va3.b(context, com.getmaya.android.R.color.abc_tint_edittext);
        }
        if (i == com.getmaya.android.R.drawable.abc_switch_track_mtrl_alpha) {
            return Va3.b(context, com.getmaya.android.R.color.abc_tint_switch_track);
        }
        if (i != com.getmaya.android.R.drawable.abc_switch_thumb_material) {
            if (i == com.getmaya.android.R.drawable.abc_btn_default_mtrl_shape) {
                return h(context, AbstractC5707lB2.c(context, com.getmaya.android.R.attr.colorButtonNormal));
            }
            if (i == com.getmaya.android.R.drawable.abc_btn_borderless_material) {
                return h(context, 0);
            }
            if (i == com.getmaya.android.R.drawable.abc_btn_colored_material) {
                return h(context, AbstractC5707lB2.c(context, com.getmaya.android.R.attr.colorAccent));
            }
            if (i == com.getmaya.android.R.drawable.abc_spinner_mtrl_am_alpha || i == com.getmaya.android.R.drawable.abc_spinner_textfield_background_material) {
                return Va3.b(context, com.getmaya.android.R.color.abc_tint_spinner);
            }
            if (e(i, (int[]) this.b)) {
                return AbstractC5707lB2.d(context, com.getmaya.android.R.attr.colorControlNormal);
            }
            if (e(i, (int[]) this.e)) {
                return Va3.b(context, com.getmaya.android.R.color.abc_tint_default);
            }
            if (e(i, (int[]) this.f)) {
                return Va3.b(context, com.getmaya.android.R.color.abc_tint_btn_checkable);
            }
            if (i == com.getmaya.android.R.drawable.abc_seekbar_thumb_material) {
                return Va3.b(context, com.getmaya.android.R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = AbstractC5707lB2.d(context, com.getmaya.android.R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = AbstractC5707lB2.b;
            iArr2[0] = AbstractC5707lB2.b(context, com.getmaya.android.R.attr.colorSwitchThumbNormal);
            iArr[1] = AbstractC5707lB2.e;
            iArr2[1] = AbstractC5707lB2.c(context, com.getmaya.android.R.attr.colorControlActivated);
            iArr[2] = AbstractC5707lB2.f;
            iArr2[2] = AbstractC5707lB2.c(context, com.getmaya.android.R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = AbstractC5707lB2.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = AbstractC5707lB2.e;
            iArr2[1] = AbstractC5707lB2.c(context, com.getmaya.android.R.attr.colorControlActivated);
            iArr[2] = AbstractC5707lB2.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public boolean o() {
        long length;
        File file = (File) this.a;
        try {
            length = file.exists() ? file.length() : 0L;
        } catch (Exception unused) {
        }
        return length == 0;
    }

    public boolean p(ActionMode actionMode, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.c;
            if (interfaceC0035Ai0 != null) {
                interfaceC0035Ai0.a();
            }
        } else if (itemId == 1) {
            InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) this.d;
            if (interfaceC0035Ai1 != null) {
                interfaceC0035Ai1.a();
            }
        } else if (itemId == 2) {
            InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) this.e;
            if (interfaceC0035Ai2 != null) {
                interfaceC0035Ai2.a();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            InterfaceC0035Ai0 interfaceC0035Ai3 = (InterfaceC0035Ai0) this.f;
            if (interfaceC0035Ai3 != null) {
                interfaceC0035Ai3.a();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    public void q(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu".toString());
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode".toString());
        }
        if (((InterfaceC0035Ai0) this.c) != null) {
            b(1, menu);
        }
        if (((InterfaceC0035Ai0) this.d) != null) {
            b(2, menu);
        }
        if (((InterfaceC0035Ai0) this.e) != null) {
            b(3, menu);
        }
        if (((InterfaceC0035Ai0) this.f) != null) {
            b(4, menu);
        }
    }

    public void s(String str, String str2, Bundle bundle) {
        int i;
        String str3;
        String strEncodeToString;
        boolean zG;
        int i2;
        PackageInfo packageInfo;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        C1678Qd0 c1678Qd0 = (C1678Qd0) this.a;
        c1678Qd0.a();
        bundle.putString("gmp_app_id", c1678Qd0.c.b);
        C6385nj c6385nj = (C6385nj) this.b;
        synchronized (c6385nj) {
            try {
                if (c6385nj.O == 0) {
                    try {
                        packageInfo = ((Context) c6385nj.R).getPackageManager().getPackageInfo("com.google.android.gms", 0);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.toString();
                        packageInfo = null;
                    }
                    if (packageInfo != null) {
                        c6385nj.O = packageInfo.versionCode;
                    }
                }
                i = c6385nj.O;
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle.putString("gmsv", Integer.toString(i));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((C6385nj) this.b).c());
        C6385nj c6385nj2 = (C6385nj) this.b;
        synchronized (c6385nj2) {
            try {
                if (((String) c6385nj2.S) == null) {
                    c6385nj2.f();
                }
                str3 = (String) c6385nj2.S;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bundle.putString("app_ver_name", str3);
        C1678Qd0 c1678Qd1 = (C1678Qd0) this.a;
        c1678Qd1.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(c1678Qd1.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String str4 = ((C2021Tl) W83.d(((C2094Ud0) ((InterfaceC2198Vd0) this.f)).d())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException unused2) {
        }
        bundle.putString("appid", (String) W83.d(((C2094Ud0) ((InterfaceC2198Vd0) this.f)).c()));
        bundle.putString("cliv", "fcm-24.1.2");
        InterfaceC8825wq0 interfaceC8825wq0 = (InterfaceC8825wq0) ((LM1) this.e).get();
        NX nx = (NX) ((LM1) this.d).get();
        if (interfaceC8825wq0 == null || nx == null) {
            return;
        }
        C7399rX c7399rX = (C7399rX) interfaceC8825wq0;
        synchronized (c7399rX) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C9093xq0 c9093xq0 = (C9093xq0) c7399rX.a.get();
            synchronized (c9093xq0) {
                zG = c9093xq0.g(jCurrentTimeMillis);
            }
            if (zG) {
                synchronized (c9093xq0) {
                    String strD = c9093xq0.d(System.currentTimeMillis());
                    c9093xq0.a.edit().putString("last-used-date", strD).commit();
                    c9093xq0.f(strD);
                }
                i2 = 3;
            } else {
                i2 = 1;
            }
        }
        if (i2 != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(AbstractC0094Ax.C(i2)));
            bundle.putString("Firebase-Client", nx.a());
        }
    }

    public C8795wi3 u(String str, String str2, Bundle bundle) {
        int i;
        try {
            s(str, str2, bundle);
            C3920eX1 c3920eX1 = (C3920eX1) this.c;
            C2305We c2305We = c3920eX1.c;
            int iL = c2305We.l();
            ExecutorC3510d00 executorC3510d00 = ExecutorC3510d00.R;
            if (iL < 12000000) {
                return c2305We.m() != 0 ? c3920eX1.a(bundle).e(executorC3510d00, new C7131qW2(20, c3920eX1, bundle)) : W83.j(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            Xh3 xh3D = Xh3.d(c3920eX1.b);
            synchronized (xh3D) {
                i = xh3D.a;
                xh3D.a = i + 1;
            }
            return xh3D.e(new Sf3(i, 1, bundle, 1)).d(executorC3510d00, Rg3.f0);
        } catch (InterruptedException | ExecutionException e) {
            return W83.j(e);
        }
    }

    public String v(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            String str = (String) ((ConcurrentLinkedQueue) this.c).poll();
            if (str == null) {
                break;
            }
            ((AtomicInteger) this.d).decrementAndGet();
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }

    public void w() {
        File file = (File) this.a;
        try {
            try {
                ArrayList arrayListL = AbstractC3946ed0.l(file);
                ArrayList arrayList = new ArrayList();
                for (Object obj : arrayListL) {
                    String str = (String) obj;
                    if ((!AbstractC8011tn2.o(str)) && AbstractC3558d93.c(str)) {
                        arrayList.add(obj);
                    }
                }
                List listD = AbstractC6552oM.D(arrayList, arrayList.size() / 2);
                AbstractC3946ed0.q(file, listD.isEmpty() ? "" : AbstractC6552oM.Q(listD, "\n", null, "\n", null, 58));
            } catch (Exception unused) {
                file.delete();
            }
        } catch (Exception unused2) {
        }
    }

    public void x(String str) {
        if (str.length() == 0) {
            return;
        }
        synchronized (this.b) {
            try {
                try {
                    if (((File) this.a).length() > 1000000) {
                        w();
                    }
                    AbstractC3946ed0.f((File) this.a, str);
                    ((File) this.a).length();
                    AbstractC5868ln2.p0(90, str);
                } catch (Exception e) {
                    e.getMessage();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
