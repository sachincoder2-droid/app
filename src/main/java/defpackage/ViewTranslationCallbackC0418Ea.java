package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: renamed from: Ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTranslationCallbackC0418Ea implements ViewTranslationCallback {
    public static final ViewTranslationCallbackC0418Ea a = new ViewTranslationCallbackC0418Ea();

    /* JADX WARN: Code duplicated, block: B:23:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[LOOP:0: B:5:0x0018->B:24:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[EDGE_INSN: B:27:0x0076->B:25:0x0076 BREAK  A[LOOP:0: B:5:0x0018->B:24:0x0073], SYNTHETIC] */
    public final boolean onClearTranslation(View view) {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        ViewOnAttachStateChangeListenerC1457Oa contentCaptureManager$ui_release = ((C6608oa) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.U = 1;
        C1495Oj1 c1495Oj1B = contentCaptureManager$ui_release.b();
        Object[] objArr = c1495Oj1B.c;
        long[] jArr = c1495Oj1B.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            C5137j42 c5137j42 = ((C7013q42) objArr[(i << 3) + i3]).a.d;
                            if (Mh3.c(c5137j42, C7548s42.w) != null) {
                                Object obj = c5137j42.O.get(AbstractC4871i42.l);
                                if (obj == null) {
                                    obj = null;
                                }
                                I0 i0 = (I0) obj;
                                if (i0 != null && (interfaceC0035Ai0 = (InterfaceC0035Ai0) i0.b) != null) {
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x007b A[LOOP:0: B:5:0x0018->B:24:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x007e A[EDGE_INSN: B:27:0x007e->B:25:0x007e BREAK  A[LOOP:0: B:5:0x0018->B:24:0x007b], SYNTHETIC] */
    public final boolean onHideTranslation(View view) {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        ViewOnAttachStateChangeListenerC1457Oa contentCaptureManager$ui_release = ((C6608oa) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.U = 1;
        C1495Oj1 c1495Oj1B = contentCaptureManager$ui_release.b();
        Object[] objArr = c1495Oj1B.c;
        long[] jArr = c1495Oj1B.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            C5137j42 c5137j42 = ((C7013q42) objArr[(i << 3) + i3]).a.d;
                            if (AbstractC2894ag3.b(Mh3.c(c5137j42, C7548s42.w), Boolean.TRUE)) {
                                Object obj = c5137j42.O.get(AbstractC4871i42.k);
                                if (obj == null) {
                                    obj = null;
                                }
                                I0 i0 = (I0) obj;
                                if (i0 != null && (interfaceC0139Bi0 = (InterfaceC0139Bi0) i0.b) != null) {
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        ViewOnAttachStateChangeListenerC1457Oa contentCaptureManager$ui_release = ((C6608oa) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.U = 2;
        C1495Oj1 c1495Oj1B = contentCaptureManager$ui_release.b();
        Object[] objArr = c1495Oj1B.c;
        long[] jArr = c1495Oj1B.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        C5137j42 c5137j42 = ((C7013q42) objArr[(i << 3) + i3]).a.d;
                        if (AbstractC2894ag3.b(Mh3.c(c5137j42, C7548s42.w), Boolean.FALSE)) {
                            Object obj = c5137j42.O.get(AbstractC4871i42.k);
                            if (obj == null) {
                                obj = null;
                            }
                            I0 i0 = (I0) obj;
                            if (i0 != null && (interfaceC0139Bi0 = (InterfaceC0139Bi0) i0.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
