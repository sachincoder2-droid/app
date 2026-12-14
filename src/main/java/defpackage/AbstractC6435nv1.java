package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: nv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6435nv1 {
    public static final C7958tc0[] a = new C7958tc0[0];
    public static final C7958tc0 b;
    public static final C6458o03 c;
    public static final C6458o03 d;

    static {
        C7958tc0 c7958tc0 = new C7958tc0(1L, "vision.barcode");
        b = c7958tc0;
        C7958tc0 c7958tc1 = new C7958tc0(1L, "vision.custom.ica");
        C7958tc0 c7958tc2 = new C7958tc0(1L, "vision.face");
        C7958tc0 c7958tc3 = new C7958tc0(1L, "vision.ica");
        C7958tc0 c7958tc4 = new C7958tc0(1L, "vision.ocr");
        C7958tc0 c7958tc5 = new C7958tc0(1L, "mlkit.langid");
        C7958tc0 c7958tc6 = new C7958tc0(1L, "mlkit.nlclassifier");
        C7958tc0 c7958tc7 = new C7958tc0(1L, "tflite_dynamite");
        C7958tc0 c7958tc8 = new C7958tc0(1L, "mlkit.barcode.ui");
        C7958tc0 c7958tc9 = new C7958tc0(1L, "mlkit.smartreply");
        C0991Jn0 c0991Jn0 = new C0991Jn0(16, (byte) 0);
        c0991Jn0.r("barcode", c7958tc0);
        c0991Jn0.r("custom_ica", c7958tc1);
        c0991Jn0.r("face", c7958tc2);
        c0991Jn0.r("ica", c7958tc3);
        c0991Jn0.r("ocr", c7958tc4);
        c0991Jn0.r("langid", c7958tc5);
        c0991Jn0.r("nlclassifier", c7958tc6);
        c0991Jn0.r("tflite_dynamite", c7958tc7);
        c0991Jn0.r("barcode_ui", c7958tc8);
        c0991Jn0.r("smart_reply", c7958tc9);
        LZ2 lz2 = (LZ2) c0991Jn0.R;
        if (lz2 != null) {
            throw lz2.a();
        }
        C6458o03 c6458o03A = C6458o03.a(c0991Jn0.P, (Object[]) c0991Jn0.Q, c0991Jn0);
        LZ2 lz3 = (LZ2) c0991Jn0.R;
        if (lz3 != null) {
            throw lz3.a();
        }
        c = c6458o03A;
        C0991Jn0 c0991Jn1 = new C0991Jn0(16, (byte) 0);
        c0991Jn1.r("com.google.android.gms.vision.barcode", c7958tc0);
        c0991Jn1.r("com.google.android.gms.vision.custom.ica", c7958tc1);
        c0991Jn1.r("com.google.android.gms.vision.face", c7958tc2);
        c0991Jn1.r("com.google.android.gms.vision.ica", c7958tc3);
        c0991Jn1.r("com.google.android.gms.vision.ocr", c7958tc4);
        c0991Jn1.r("com.google.android.gms.mlkit.langid", c7958tc5);
        c0991Jn1.r("com.google.android.gms.mlkit.nlclassifier", c7958tc6);
        c0991Jn1.r("com.google.android.gms.tflite_dynamite", c7958tc7);
        c0991Jn1.r("com.google.android.gms.mlkit_smartreply", c7958tc9);
        LZ2 lz4 = (LZ2) c0991Jn1.R;
        if (lz4 != null) {
            throw lz4.a();
        }
        C6458o03 c6458o03A2 = C6458o03.a(c0991Jn1.P, (Object[]) c0991Jn1.Q, c0991Jn1);
        LZ2 lz5 = (LZ2) c0991Jn1.R;
        if (lz5 != null) {
            throw lz5.a();
        }
        d = c6458o03A2;
    }

    public static void a(Context context, List list) {
        C8795wi3 c8795wi3B;
        C0155Bm0.b.getClass();
        if (C0155Bm0.a(context) < 221500000) {
            Intent intent = new Intent();
            intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
            intent.setAction("com.google.android.gms.vision.DEPENDENCY");
            intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
            intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
            context.sendBroadcast(intent);
            return;
        }
        C7958tc0[] c7958tc0ArrB = b(c, list);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C5292je3(c7958tc0ArrB, 0));
        Je3.c("APIs must not be empty.", !arrayList.isEmpty());
        C3929eZ2 c3929eZ2 = new C3929eZ2(context, C3929eZ2.j, InterfaceC2405Xd.a, C9345ym0.b);
        C9039xe c9039xeA = C9039xe.a(arrayList, true);
        if (c9039xeA.O.isEmpty()) {
            c8795wi3B = W83.k(new C5578ki1(0, false));
        } else {
            C6137mo c6137mo = new C6137mo();
            c6137mo.S = new C7958tc0[]{A73.a};
            c6137mo.P = true;
            c6137mo.Q = 27304;
            c6137mo.R = new RF0(c3929eZ2, c9039xeA);
            c8795wi3B = c3929eZ2.b(0, c6137mo.b());
        }
        C6718oz0 c6718oz0 = new C6718oz0();
        c8795wi3B.getClass();
        c8795wi3B.b(AbstractC2376Wv2.a, c6718oz0);
    }

    public static C7958tc0[] b(C6458o03 c6458o03, List list) {
        C7958tc0[] c7958tc0Arr = new C7958tc0[list.size()];
        for (int i = 0; i < list.size(); i++) {
            C7958tc0 c7958tc0 = (C7958tc0) c6458o03.get(list.get(i));
            Je3.h(c7958tc0);
            c7958tc0Arr[i] = c7958tc0;
        }
        return c7958tc0Arr;
    }
}
