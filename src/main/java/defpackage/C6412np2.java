package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: np2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6412np2 {
    public final String g;
    public final Rg3 h;
    public final C9124xy i;
    public final LS1 j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public C0362Dm q;
    public final C6723p00 s;
    public final C7416rb v;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final C7324rE0 t = new C7324rE0();
    public final C1563Pa1 u = new C1563Pa1(7);

    public C6412np2(Context context, String str, C5913lz c5913lz, Rg3 rg3) throws C0102Az {
        Object objSingletonList;
        long[] jArr;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        str.getClass();
        this.g = str;
        rg3.getClass();
        this.h = rg3;
        this.j = new LS1(19);
        this.s = C6723p00.b(context);
        try {
            C9124xy c9124xyB = c5913lz.b(str);
            this.i = c9124xyB;
            Integer num = (Integer) c9124xyB.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.k = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) c9124xyB.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 3) {
                        this.l = true;
                    } else if (i == 6) {
                        this.m = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i == 16) {
                        this.p = true;
                    }
                }
            }
            this.v = new C7416rb(this.i);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            C6680op2 c6680op2 = new C6680op2();
            EnumC6948pp2 enumC6948pp2 = EnumC6948pp2.MAXIMUM;
            AbstractC9355yo2.k(1, enumC6948pp2, 0L, c6680op2);
            C6680op2 c6680op2H = AbstractC9355yo2.h(arrayList2, c6680op2);
            AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H);
            C6680op2 c6680op2H2 = AbstractC9355yo2.h(arrayList2, c6680op2H);
            AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H2);
            C6680op2 c6680op2H3 = AbstractC9355yo2.h(arrayList2, c6680op2H2);
            EnumC6948pp2 enumC6948pp3 = EnumC6948pp2.PREVIEW;
            c6680op2H3.a(new C9076xm(1, enumC6948pp3, 0L));
            AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H3);
            C6680op2 c6680op2H4 = AbstractC9355yo2.h(arrayList2, c6680op2H3);
            c6680op2H4.a(new C9076xm(2, enumC6948pp3, 0L));
            AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H4);
            C6680op2 c6680op2H5 = AbstractC9355yo2.h(arrayList2, c6680op2H4);
            c6680op2H5.a(new C9076xm(1, enumC6948pp3, 0L));
            AbstractC9355yo2.k(1, enumC6948pp3, 0L, c6680op2H5);
            C6680op2 c6680op2H6 = AbstractC9355yo2.h(arrayList2, c6680op2H5);
            c6680op2H6.a(new C9076xm(1, enumC6948pp3, 0L));
            AbstractC9355yo2.k(2, enumC6948pp3, 0L, c6680op2H6);
            C6680op2 c6680op2H7 = AbstractC9355yo2.h(arrayList2, c6680op2H6);
            c6680op2H7.a(new C9076xm(1, enumC6948pp3, 0L));
            c6680op2H7.a(new C9076xm(2, enumC6948pp3, 0L));
            AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H7);
            arrayList2.add(c6680op2H7);
            arrayList.addAll(arrayList2);
            int i2 = this.k;
            EnumC6948pp2 enumC6948pp4 = EnumC6948pp2.RECORD;
            if (i2 == 0 || i2 == 1 || i2 == 3) {
                ArrayList arrayList3 = new ArrayList();
                C6680op2 c6680op3 = new C6680op2();
                c6680op3.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(1, enumC6948pp4, 0L, c6680op3);
                C6680op2 c6680op2H8 = AbstractC9355yo2.h(arrayList3, c6680op3);
                c6680op2H8.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp4, 0L, c6680op2H8);
                C6680op2 c6680op2H9 = AbstractC9355yo2.h(arrayList3, c6680op2H8);
                c6680op2H9.a(new C9076xm(2, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp4, 0L, c6680op2H9);
                C6680op2 c6680op2H10 = AbstractC9355yo2.h(arrayList3, c6680op2H9);
                c6680op2H10.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op2H10.a(new C9076xm(1, enumC6948pp4, 0L));
                AbstractC9355yo2.k(3, enumC6948pp4, 0L, c6680op2H10);
                C6680op2 c6680op2H11 = AbstractC9355yo2.h(arrayList3, c6680op2H10);
                c6680op2H11.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op2H11.a(new C9076xm(2, enumC6948pp4, 0L));
                AbstractC9355yo2.k(3, enumC6948pp4, 0L, c6680op2H11);
                C6680op2 c6680op2H12 = AbstractC9355yo2.h(arrayList3, c6680op2H11);
                c6680op2H12.a(new C9076xm(2, enumC6948pp3, 0L));
                c6680op2H12.a(new C9076xm(2, enumC6948pp3, 0L));
                AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H12);
                arrayList3.add(c6680op2H12);
                arrayList.addAll(arrayList3);
            }
            EnumC6948pp2 enumC6948pp5 = EnumC6948pp2.VGA;
            if (i2 == 1 || i2 == 3) {
                ArrayList arrayList4 = new ArrayList();
                C6680op2 c6680op4 = new C6680op2();
                c6680op4.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(1, enumC6948pp2, 0L, c6680op4);
                C6680op2 c6680op2H13 = AbstractC9355yo2.h(arrayList4, c6680op4);
                c6680op2H13.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H13);
                C6680op2 c6680op2H14 = AbstractC9355yo2.h(arrayList4, c6680op2H13);
                c6680op2H14.a(new C9076xm(2, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H14);
                C6680op2 c6680op2H15 = AbstractC9355yo2.h(arrayList4, c6680op2H14);
                c6680op2H15.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op2H15.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H15);
                C6680op2 c6680op2H16 = AbstractC9355yo2.h(arrayList4, c6680op2H15);
                c6680op2H16.a(new C9076xm(2, enumC6948pp5, 0L));
                c6680op2H16.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H16);
                C6680op2 c6680op2H17 = AbstractC9355yo2.h(arrayList4, c6680op2H16);
                c6680op2H17.a(new C9076xm(2, enumC6948pp5, 0L));
                c6680op2H17.a(new C9076xm(2, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H17);
                arrayList4.add(c6680op2H17);
                arrayList.addAll(arrayList4);
            }
            if (this.l) {
                ArrayList arrayList5 = new ArrayList();
                C6680op2 c6680op5 = new C6680op2();
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op5);
                C6680op2 c6680op2H18 = AbstractC9355yo2.h(arrayList5, c6680op5);
                c6680op2H18.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H18);
                C6680op2 c6680op2H19 = AbstractC9355yo2.h(arrayList5, c6680op2H18);
                c6680op2H19.a(new C9076xm(2, enumC6948pp3, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H19);
                C6680op2 c6680op2H20 = AbstractC9355yo2.h(arrayList5, c6680op2H19);
                c6680op2H20.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op2H20.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H20);
                C6680op2 c6680op2H21 = AbstractC9355yo2.h(arrayList5, c6680op2H20);
                c6680op2H21.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op2H21.a(new C9076xm(2, enumC6948pp3, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H21);
                C6680op2 c6680op2H22 = AbstractC9355yo2.h(arrayList5, c6680op2H21);
                c6680op2H22.a(new C9076xm(2, enumC6948pp3, 0L));
                c6680op2H22.a(new C9076xm(2, enumC6948pp3, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H22);
                C6680op2 c6680op2H23 = AbstractC9355yo2.h(arrayList5, c6680op2H22);
                c6680op2H23.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op2H23.a(new C9076xm(3, enumC6948pp2, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H23);
                C6680op2 c6680op2H24 = AbstractC9355yo2.h(arrayList5, c6680op2H23);
                c6680op2H24.a(new C9076xm(2, enumC6948pp3, 0L));
                c6680op2H24.a(new C9076xm(3, enumC6948pp2, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H24);
                arrayList5.add(c6680op2H24);
                arrayList.addAll(arrayList5);
            }
            if (this.m && i2 == 0) {
                ArrayList arrayList6 = new ArrayList();
                C6680op2 c6680op6 = new C6680op2();
                c6680op6.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(1, enumC6948pp2, 0L, c6680op6);
                C6680op2 c6680op2H25 = AbstractC9355yo2.h(arrayList6, c6680op6);
                c6680op2H25.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H25);
                C6680op2 c6680op2H26 = AbstractC9355yo2.h(arrayList6, c6680op2H25);
                c6680op2H26.a(new C9076xm(2, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H26);
                arrayList6.add(c6680op2H26);
                arrayList.addAll(arrayList6);
            }
            if (i2 == 3) {
                ArrayList arrayList7 = new ArrayList();
                C6680op2 c6680op7 = new C6680op2();
                c6680op7.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op7.a(new C9076xm(1, enumC6948pp5, 0L));
                c6680op7.a(new C9076xm(2, enumC6948pp2, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op7);
                C6680op2 c6680op2H27 = AbstractC9355yo2.h(arrayList7, c6680op7);
                c6680op2H27.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op2H27.a(new C9076xm(1, enumC6948pp5, 0L));
                c6680op2H27.a(new C9076xm(3, enumC6948pp2, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H27);
                arrayList7.add(c6680op2H27);
                arrayList.addAll(arrayList7);
            }
            ArrayList arrayList8 = this.a;
            arrayList8.addAll(arrayList);
            if (((X80) this.j.O) == null) {
                objSingletonList = new ArrayList();
            } else {
                C6680op2 c6680op8 = X80.a;
                String str2 = Build.DEVICE;
                boolean z = "heroqltevzw".equalsIgnoreCase(str2) || "heroqltetmo".equalsIgnoreCase(str2);
                C6680op2 c6680op9 = X80.a;
                if (z) {
                    ArrayList arrayList9 = new ArrayList();
                    objSingletonList = arrayList9;
                    if (this.g.equals("1")) {
                        arrayList9.add(c6680op9);
                        objSingletonList = arrayList9;
                    }
                } else {
                    String str3 = Build.BRAND;
                    if (!"samsung".equalsIgnoreCase(str3) ? false : X80.d.contains(Build.MODEL.toUpperCase(Locale.US))) {
                        ArrayList arrayList10 = new ArrayList();
                        objSingletonList = arrayList10;
                        if (i2 == 0) {
                            arrayList10.add(c6680op9);
                            arrayList10.add(X80.b);
                            objSingletonList = arrayList10;
                        }
                    } else {
                        objSingletonList = !"google".equalsIgnoreCase(str3) ? false : X80.e.contains(Build.MODEL.toUpperCase(Locale.US)) ? Collections.singletonList(X80.c) : Collections.emptyList();
                    }
                }
            }
            arrayList8.addAll(objSingletonList);
            if (this.p) {
                ArrayList arrayList11 = new ArrayList();
                C6680op2 c6680op10 = new C6680op2();
                EnumC6948pp2 enumC6948pp6 = EnumC6948pp2.ULTRA_MAXIMUM;
                c6680op10.a(new C9076xm(2, enumC6948pp6, 0L));
                c6680op10.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(1, enumC6948pp4, 0L, c6680op10);
                C6680op2 c6680op2H28 = AbstractC9355yo2.h(arrayList11, c6680op10);
                c6680op2H28.a(new C9076xm(3, enumC6948pp6, 0L));
                c6680op2H28.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(1, enumC6948pp4, 0L, c6680op2H28);
                C6680op2 c6680op2H29 = AbstractC9355yo2.h(arrayList11, c6680op2H28);
                c6680op2H29.a(new C9076xm(4, enumC6948pp6, 0L));
                c6680op2H29.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(1, enumC6948pp4, 0L, c6680op2H29);
                C6680op2 c6680op2H30 = AbstractC9355yo2.h(arrayList11, c6680op2H29);
                c6680op2H30.a(new C9076xm(2, enumC6948pp6, 0L));
                c6680op2H30.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H30);
                C6680op2 c6680op2H31 = AbstractC9355yo2.h(arrayList11, c6680op2H30);
                c6680op2H31.a(new C9076xm(3, enumC6948pp6, 0L));
                c6680op2H31.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H31);
                C6680op2 c6680op2H32 = AbstractC9355yo2.h(arrayList11, c6680op2H31);
                c6680op2H32.a(new C9076xm(4, enumC6948pp6, 0L));
                c6680op2H32.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H32);
                C6680op2 c6680op2H33 = AbstractC9355yo2.h(arrayList11, c6680op2H32);
                c6680op2H33.a(new C9076xm(2, enumC6948pp6, 0L));
                c6680op2H33.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H33);
                C6680op2 c6680op2H34 = AbstractC9355yo2.h(arrayList11, c6680op2H33);
                c6680op2H34.a(new C9076xm(3, enumC6948pp6, 0L));
                c6680op2H34.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H34);
                C6680op2 c6680op2H35 = AbstractC9355yo2.h(arrayList11, c6680op2H34);
                c6680op2H35.a(new C9076xm(4, enumC6948pp6, 0L));
                c6680op2H35.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H35);
                C6680op2 c6680op2H36 = AbstractC9355yo2.h(arrayList11, c6680op2H35);
                c6680op2H36.a(new C9076xm(2, enumC6948pp6, 0L));
                c6680op2H36.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H36);
                C6680op2 c6680op2H37 = AbstractC9355yo2.h(arrayList11, c6680op2H36);
                c6680op2H37.a(new C9076xm(3, enumC6948pp6, 0L));
                c6680op2H37.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H37);
                C6680op2 c6680op2H38 = AbstractC9355yo2.h(arrayList11, c6680op2H37);
                c6680op2H38.a(new C9076xm(4, enumC6948pp6, 0L));
                c6680op2H38.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(4, enumC6948pp2, 0L, c6680op2H38);
                arrayList11.add(c6680op2H38);
                this.b.addAll(arrayList11);
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.n = zHasSystemFeature;
            EnumC6948pp2 enumC6948pp7 = EnumC6948pp2.s1440p;
            if (zHasSystemFeature) {
                ArrayList arrayList12 = new ArrayList();
                C6680op2 c6680op11 = new C6680op2();
                AbstractC9355yo2.k(2, enumC6948pp7, 0L, c6680op11);
                C6680op2 c6680op2H39 = AbstractC9355yo2.h(arrayList12, c6680op11);
                AbstractC9355yo2.k(1, enumC6948pp7, 0L, c6680op2H39);
                C6680op2 c6680op2H40 = AbstractC9355yo2.h(arrayList12, c6680op2H39);
                AbstractC9355yo2.k(3, enumC6948pp7, 0L, c6680op2H40);
                C6680op2 c6680op2H41 = AbstractC9355yo2.h(arrayList12, c6680op2H40);
                EnumC6948pp2 enumC6948pp8 = EnumC6948pp2.s720p;
                c6680op2H41.a(new C9076xm(2, enumC6948pp8, 0L));
                AbstractC9355yo2.k(3, enumC6948pp7, 0L, c6680op2H41);
                C6680op2 c6680op2H42 = AbstractC9355yo2.h(arrayList12, c6680op2H41);
                c6680op2H42.a(new C9076xm(1, enumC6948pp8, 0L));
                AbstractC9355yo2.k(3, enumC6948pp7, 0L, c6680op2H42);
                C6680op2 c6680op2H43 = AbstractC9355yo2.h(arrayList12, c6680op2H42);
                c6680op2H43.a(new C9076xm(2, enumC6948pp8, 0L));
                AbstractC9355yo2.k(2, enumC6948pp7, 0L, c6680op2H43);
                C6680op2 c6680op2H44 = AbstractC9355yo2.h(arrayList12, c6680op2H43);
                c6680op2H44.a(new C9076xm(2, enumC6948pp8, 0L));
                AbstractC9355yo2.k(1, enumC6948pp7, 0L, c6680op2H44);
                C6680op2 c6680op2H45 = AbstractC9355yo2.h(arrayList12, c6680op2H44);
                c6680op2H45.a(new C9076xm(1, enumC6948pp8, 0L));
                AbstractC9355yo2.k(2, enumC6948pp7, 0L, c6680op2H45);
                C6680op2 c6680op2H46 = AbstractC9355yo2.h(arrayList12, c6680op2H45);
                c6680op2H46.a(new C9076xm(1, enumC6948pp8, 0L));
                AbstractC9355yo2.k(1, enumC6948pp7, 0L, c6680op2H46);
                arrayList12.add(c6680op2H46);
                this.c.addAll(arrayList12);
            }
            if (this.v.P) {
                ArrayList arrayList13 = new ArrayList();
                C6680op2 c6680op12 = new C6680op2();
                AbstractC9355yo2.k(1, enumC6948pp2, 0L, c6680op12);
                C6680op2 c6680op2H47 = AbstractC9355yo2.h(arrayList13, c6680op12);
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H47);
                C6680op2 c6680op2H48 = AbstractC9355yo2.h(arrayList13, c6680op2H47);
                c6680op2H48.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(3, enumC6948pp2, 0L, c6680op2H48);
                C6680op2 c6680op2H49 = AbstractC9355yo2.h(arrayList13, c6680op2H48);
                c6680op2H49.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H49);
                C6680op2 c6680op2H50 = AbstractC9355yo2.h(arrayList13, c6680op2H49);
                c6680op2H50.a(new C9076xm(2, enumC6948pp3, 0L));
                AbstractC9355yo2.k(2, enumC6948pp2, 0L, c6680op2H50);
                C6680op2 c6680op2H51 = AbstractC9355yo2.h(arrayList13, c6680op2H50);
                c6680op2H51.a(new C9076xm(1, enumC6948pp3, 0L));
                AbstractC9355yo2.k(1, enumC6948pp4, 0L, c6680op2H51);
                C6680op2 c6680op2H52 = AbstractC9355yo2.h(arrayList13, c6680op2H51);
                c6680op2H52.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op2H52.a(new C9076xm(1, enumC6948pp4, 0L));
                AbstractC9355yo2.k(2, enumC6948pp4, 0L, c6680op2H52);
                C6680op2 c6680op2H53 = AbstractC9355yo2.h(arrayList13, c6680op2H52);
                c6680op2H53.a(new C9076xm(1, enumC6948pp3, 0L));
                c6680op2H53.a(new C9076xm(1, enumC6948pp4, 0L));
                AbstractC9355yo2.k(3, enumC6948pp4, 0L, c6680op2H53);
                arrayList13.add(c6680op2H53);
                this.e.addAll(arrayList13);
            }
            C9124xy c9124xy = this.i;
            C0358Dl c0358Dl = AbstractC5065in2.a;
            int i3 = Build.VERSION.SDK_INT;
            boolean z2 = (i3 < 33 || (jArr = (long[]) c9124xy.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
            this.o = z2;
            if (z2 && i3 >= 33) {
                ArrayList arrayList14 = new ArrayList();
                C6680op2 c6680op13 = new C6680op2();
                AbstractC9355yo2.k(1, enumC6948pp7, 4L, c6680op13);
                C6680op2 c6680op2H54 = AbstractC9355yo2.h(arrayList14, c6680op13);
                AbstractC9355yo2.k(2, enumC6948pp7, 4L, c6680op2H54);
                C6680op2 c6680op2H55 = AbstractC9355yo2.h(arrayList14, c6680op2H54);
                AbstractC9355yo2.k(1, enumC6948pp4, 3L, c6680op2H55);
                C6680op2 c6680op2H56 = AbstractC9355yo2.h(arrayList14, c6680op2H55);
                AbstractC9355yo2.k(2, enumC6948pp4, 3L, c6680op2H56);
                C6680op2 c6680op2H57 = AbstractC9355yo2.h(arrayList14, c6680op2H56);
                AbstractC9355yo2.k(3, enumC6948pp2, 2L, c6680op2H57);
                C6680op2 c6680op2H58 = AbstractC9355yo2.h(arrayList14, c6680op2H57);
                AbstractC9355yo2.k(2, enumC6948pp2, 2L, c6680op2H58);
                C6680op2 c6680op2H59 = AbstractC9355yo2.h(arrayList14, c6680op2H58);
                c6680op2H59.a(new C9076xm(1, enumC6948pp3, 1L));
                AbstractC9355yo2.k(3, enumC6948pp2, 2L, c6680op2H59);
                C6680op2 c6680op2H60 = AbstractC9355yo2.h(arrayList14, c6680op2H59);
                c6680op2H60.a(new C9076xm(1, enumC6948pp3, 1L));
                AbstractC9355yo2.k(2, enumC6948pp2, 2L, c6680op2H60);
                C6680op2 c6680op2H61 = AbstractC9355yo2.h(arrayList14, c6680op2H60);
                c6680op2H61.a(new C9076xm(1, enumC6948pp3, 1L));
                AbstractC9355yo2.k(1, enumC6948pp4, 3L, c6680op2H61);
                C6680op2 c6680op2H62 = AbstractC9355yo2.h(arrayList14, c6680op2H61);
                c6680op2H62.a(new C9076xm(1, enumC6948pp3, 1L));
                AbstractC9355yo2.k(2, enumC6948pp4, 3L, c6680op2H62);
                C6680op2 c6680op2H63 = AbstractC9355yo2.h(arrayList14, c6680op2H62);
                c6680op2H63.a(new C9076xm(1, enumC6948pp3, 1L));
                AbstractC9355yo2.k(2, enumC6948pp3, 1L, c6680op2H63);
                C6680op2 c6680op2H64 = AbstractC9355yo2.h(arrayList14, c6680op2H63);
                c6680op2H64.a(new C9076xm(1, enumC6948pp3, 1L));
                c6680op2H64.a(new C9076xm(1, enumC6948pp4, 3L));
                AbstractC9355yo2.k(3, enumC6948pp4, 2L, c6680op2H64);
                C6680op2 c6680op2H65 = AbstractC9355yo2.h(arrayList14, c6680op2H64);
                c6680op2H65.a(new C9076xm(1, enumC6948pp3, 1L));
                c6680op2H65.a(new C9076xm(2, enumC6948pp4, 3L));
                AbstractC9355yo2.k(3, enumC6948pp4, 2L, c6680op2H65);
                C6680op2 c6680op2H66 = AbstractC9355yo2.h(arrayList14, c6680op2H65);
                c6680op2H66.a(new C9076xm(1, enumC6948pp3, 1L));
                c6680op2H66.a(new C9076xm(2, enumC6948pp3, 1L));
                AbstractC9355yo2.k(3, enumC6948pp2, 2L, c6680op2H66);
                arrayList14.add(c6680op2H66);
                this.f.addAll(arrayList14);
            }
            b();
        } catch (C4571gy e) {
            throw new C0102Az(e);
        }
    }

    public static Size c(StreamConfigurationMap streamConfigurationMap, int i, boolean z) {
        Size[] sizeArrA;
        Size[] outputSizes = i == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        C3611dN c3611dN = new C3611dN(false);
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), c3611dN);
        Size size2 = AbstractC2504Yb2.a;
        if (z && (sizeArrA = AbstractC6144mp2.a(streamConfigurationMap, i)) != null && sizeArrA.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrA), c3611dN);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), c3611dN);
    }

    public static int e(Range range, Range range2) {
        Re3.f("Ranges must not intersect", (range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true);
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int f(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public final boolean a(C8808wm c8808wm, List list) {
        List list2;
        HashMap map = this.d;
        if (map.containsKey(c8808wm)) {
            list2 = (List) map.get(c8808wm);
        } else {
            ArrayList arrayList = new ArrayList();
            int i = c8808wm.b;
            int i2 = c8808wm.a;
            if (i == 8) {
                if (i2 != 1) {
                    ArrayList arrayList2 = this.a;
                    if (i2 != 2) {
                        arrayList.addAll(arrayList2);
                    } else {
                        arrayList.addAll(this.b);
                        arrayList.addAll(arrayList2);
                    }
                } else {
                    arrayList = this.c;
                }
            } else if (i == 10 && i2 == 0) {
                arrayList.addAll(this.e);
            }
            map.put(c8808wm, arrayList);
            list2 = arrayList;
        }
        Iterator it = list2.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z = ((C6680op2) it.next()).c(list) != null;
            if (z) {
                break;
            }
        }
        return z;
    }

    public final void b() {
        Size size;
        Size size2;
        Size sizeE = this.s.e();
        try {
            int i = Integer.parseInt(this.g);
            this.h.getClass();
            CamcorderProfile camcorderProfile = null;
            CamcorderProfile camcorderProfile2 = CamcorderProfile.hasProfile(i, 1) ? CamcorderProfile.get(i, 1) : null;
            if (camcorderProfile2 != null) {
                size2 = new Size(camcorderProfile2.videoFrameWidth, camcorderProfile2.videoFrameHeight);
            } else {
                size = AbstractC2504Yb2.d;
                if (CamcorderProfile.hasProfile(i, 10)) {
                    camcorderProfile = CamcorderProfile.get(i, 10);
                } else if (CamcorderProfile.hasProfile(i, 8)) {
                    camcorderProfile = CamcorderProfile.get(i, 8);
                } else if (CamcorderProfile.hasProfile(i, 12)) {
                    camcorderProfile = CamcorderProfile.get(i, 12);
                } else if (CamcorderProfile.hasProfile(i, 6)) {
                    camcorderProfile = CamcorderProfile.get(i, 6);
                } else if (CamcorderProfile.hasProfile(i, 5)) {
                    camcorderProfile = CamcorderProfile.get(i, 5);
                } else if (CamcorderProfile.hasProfile(i, 4)) {
                    camcorderProfile = CamcorderProfile.get(i, 4);
                }
                if (camcorderProfile != null) {
                    size = new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
                }
                size2 = size;
            }
        } catch (NumberFormatException unused) {
            Size[] outputSizes = ((StreamConfigurationMap) ((RF0) this.i.b().O).P).getOutputSizes(MediaRecorder.class);
            if (outputSizes != null) {
                Arrays.sort(outputSizes, new C3611dN(true));
                int length = outputSizes.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        size = AbstractC2504Yb2.d;
                        break;
                    }
                    Size size3 = outputSizes[i2];
                    int width = size3.getWidth();
                    Size size4 = AbstractC2504Yb2.f;
                    if (width <= size4.getWidth() && size3.getHeight() <= size4.getHeight()) {
                        size = size3;
                        break;
                    }
                    i2++;
                }
            } else {
                size = AbstractC2504Yb2.d;
            }
        }
        this.q = new C0362Dm(AbstractC2504Yb2.c, new HashMap(), sizeE, new HashMap(), size2, new HashMap(), new HashMap());
    }

    public final List d(C8808wm c8808wm, List list) {
        C0358Dl c0358Dl = AbstractC5065in2.a;
        if (c8808wm.a == 0 && c8808wm.b == 8) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                List listC = ((C6680op2) it.next()).c(list);
                if (listC != null) {
                    return listC;
                }
            }
        }
        return null;
    }

    public final Pair g(int i, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i2, HashMap map, HashMap map2) {
        int outputMinFrameDuration;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C6661ol c6661ol = (C6661ol) it.next();
            arrayList4.add(c6661ol.a);
            if (map != null) {
                map.put(Integer.valueOf(arrayList4.size() - 1), c6661ol);
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            Size size = (Size) list.get(i3);
            QI2 qi2 = (QI2) arrayList2.get(((Integer) arrayList3.get(i3)).intValue());
            int iO = qi2.o();
            arrayList4.add(C9076xm.a(i, iO, size, h(iO)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList4.size() - 1), qi2);
            }
            try {
                outputMinFrameDuration = (int) (1.0E9d / ((StreamConfigurationMap) this.i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(qi2.o(), size));
            } catch (Exception unused) {
                outputMinFrameDuration = 0;
            }
            i2 = Math.min(i2, outputMinFrameDuration);
        }
        return new Pair(arrayList4, Integer.valueOf(i2));
    }

    public final C0362Dm h(int i) {
        StreamConfigurationMap streamConfigurationMap;
        ArrayList arrayList = this.r;
        if (!arrayList.contains(Integer.valueOf(i))) {
            i(this.q.b, AbstractC2504Yb2.e, i);
            i(this.q.d, AbstractC2504Yb2.g, i);
            Map map = this.q.f;
            C9124xy c9124xy = this.i;
            Size sizeC = c((StreamConfigurationMap) ((RF0) c9124xy.b().O).P, i, true);
            if (sizeC != null) {
                map.put(Integer.valueOf(i), sizeC);
            }
            Map map2 = this.q.g;
            if (Build.VERSION.SDK_INT >= 31 && this.p && (streamConfigurationMap = (StreamConfigurationMap) c9124xy.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) != null) {
                map2.put(Integer.valueOf(i), c(streamConfigurationMap, i, true));
            }
            arrayList.add(Integer.valueOf(i));
        }
        return this.q;
    }

    public final void i(Map map, Size size, int i) {
        if (this.n) {
            Size sizeC = c((StreamConfigurationMap) ((RF0) this.i.b().O).P, i, false);
            Integer numValueOf = Integer.valueOf(i);
            if (sizeC != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeC), new C3611dN(false));
            }
            map.put(numValueOf, size);
        }
    }
}
