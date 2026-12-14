package defpackage;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: renamed from: ui1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8257ui1 {
    public long a;
    public final SparseLongArray b = new SparseLongArray();
    public final SparseBooleanArray c = new SparseBooleanArray();
    public final ArrayList d = new ArrayList();
    public int e = -1;
    public int f = -1;

    /* JADX WARN: Code duplicated, block: B:101:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ae A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0147  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0150  */
    /* JADX WARN: Code duplicated, block: B:82:0x0156  */
    /* JADX WARN: Code duplicated, block: B:83:0x0159  */
    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0162  */
    /* JADX WARN: Code duplicated, block: B:86:0x0167  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0188  */
    public final YJ1 a(MotionEvent motionEvent, PJ1 pj1) {
        int i;
        int i2;
        long jValueAt;
        long j;
        long jO;
        long jA;
        long jC;
        int toolType;
        int i3;
        int historySize;
        int i4;
        char c;
        char c2;
        long jA2;
        float historicalX;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.b;
        SparseBooleanArray sparseBooleanArray = this.c;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.e || source != this.f) {
                this.e = toolType2;
                this.f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        long j2 = 1;
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j3 = this.a;
                this.a = j3 + 1;
                sparseLongArray.put(pointerId, j3);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 == 9) {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j4 = this.a;
                this.a = j4 + 1;
                sparseLongArray.put(pointerId2, j4);
            }
        }
        boolean z = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z2 = actionMasked == 8;
        if (z) {
            i = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i = 1;
        }
        int actionIndex2 = actionMasked != i ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i5 = 0;
        while (i5 < pointerCount) {
            boolean z3 = (z || i5 == actionIndex2 || (z2 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i5);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j5 = this.a;
                this.a = j5 + j2;
                sparseLongArray.put(pointerId3, j5);
                jValueAt = j5;
            }
            float pressure = motionEvent.getPressure(i5);
            long jA3 = R73.a(motionEvent.getX(i5), motionEvent.getY(i5));
            long jA4 = C1935Sp1.a(jA3, 0.0f, 3);
            if (i5 == 0) {
                jA = R73.a(motionEvent.getRawX(), motionEvent.getRawY());
                jC = ((C6608oa) pj1).C(jA);
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    jA = C8525vi1.a.a(motionEvent, i5);
                    jC = ((C6608oa) pj1).C(jA);
                } else {
                    j = jA3;
                    jO = ((C6608oa) pj1).o(jA3);
                }
                toolType = motionEvent.getToolType(i5);
                if (toolType == 0) {
                    if (toolType != 1) {
                        i3 = 1;
                    } else if (toolType != 2) {
                        i3 = 3;
                    } else if (toolType != 3) {
                        i3 = 2;
                    } else if (toolType != 4) {
                        i3 = 4;
                    }
                    ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                    historySize = motionEvent.getHistorySize();
                    for (i4 = 0; i4 < historySize; i4++) {
                        historicalX = motionEvent.getHistoricalX(i5, i4);
                        float historicalY = motionEvent.getHistoricalY(i5, i4);
                        if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                            long jA5 = R73.a(historicalX, historicalY);
                            arrayList2.add(new C1834Rq0(motionEvent.getHistoricalEventTime(i4), jA5, jA5));
                        }
                    }
                    if (motionEvent.getActionMasked() == 8) {
                        c = '\n';
                        c2 = '\t';
                        jA2 = R73.a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                    } else {
                        c = '\n';
                        c2 = '\t';
                        jA2 = 0;
                    }
                    arrayList.add(new BJ1(jValueAt, motionEvent.getEventTime(), jO, j, z3, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i5), false), arrayList2, jA2, jA4));
                    i5++;
                    z = z;
                    z2 = z2;
                    j2 = 1;
                }
                i3 = 0;
                ArrayList arrayList3 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                while (i4 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i5, i4);
                    float historicalY2 = motionEvent.getHistoricalY(i5, i4);
                    if (Float.isInfinite(historicalX)) {
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c = '\n';
                    c2 = '\t';
                    jA2 = R73.a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    c = '\n';
                    c2 = '\t';
                    jA2 = 0;
                }
                arrayList.add(new BJ1(jValueAt, motionEvent.getEventTime(), jO, j, z3, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i5), false), arrayList3, jA2, jA4));
                i5++;
                z = z;
                z2 = z2;
                j2 = 1;
            }
            jO = jA;
            j = jC;
            toolType = motionEvent.getToolType(i5);
            if (toolType == 0) {
                if (toolType != 1) {
                    i3 = 1;
                } else if (toolType != 2) {
                    i3 = 3;
                } else if (toolType != 3) {
                    i3 = 2;
                } else if (toolType != 4) {
                    i3 = 4;
                }
                ArrayList arrayList4 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                while (i4 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i5, i4);
                    float historicalY3 = motionEvent.getHistoricalY(i5, i4);
                    if (Float.isInfinite(historicalX)) {
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c = '\n';
                    c2 = '\t';
                    jA2 = R73.a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    c = '\n';
                    c2 = '\t';
                    jA2 = 0;
                }
                arrayList.add(new BJ1(jValueAt, motionEvent.getEventTime(), jO, j, z3, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i5), false), arrayList4, jA2, jA4));
                i5++;
                z = z;
                z2 = z2;
                j2 = 1;
            }
            i3 = 0;
            ArrayList arrayList5 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i4 < historySize) {
                historicalX = motionEvent.getHistoricalX(i5, i4);
                float historicalY4 = motionEvent.getHistoricalY(i5, i4);
                if (Float.isInfinite(historicalX)) {
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                c = '\n';
                c2 = '\t';
                jA2 = R73.a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                c = '\n';
                c2 = '\t';
                jA2 = 0;
            }
            arrayList.add(new BJ1(jValueAt, motionEvent.getEventTime(), jO, j, z3, pressure, i3, sparseBooleanArray.get(motionEvent.getPointerId(i5), false), arrayList5, jA2, jA4));
            i5++;
            z = z;
            z2 = z2;
            j2 = 1;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i2 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i2 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i6 = i2;
                while (true) {
                    if (i6 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i6) == iKeyAt) {
                        break;
                    }
                    i6++;
                }
            }
        }
        motionEvent.getEventTime();
        return new YJ1(14, arrayList, motionEvent);
    }
}
