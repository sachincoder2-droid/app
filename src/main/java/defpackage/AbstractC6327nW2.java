package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.getmaya.android.R;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: nW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6327nW2 {
    public static final Object a = new Object();

    public static final float a(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    public static final C5791lW2 b(Context context, QQ qq) {
        C6862pW1 c6862pW1;
        int i;
        boolean zContainsKey;
        C6595oW2 c6595oW2 = new C6595oW2(qq.b);
        Context applicationContext = context.getApplicationContext();
        if (context.getResources().getBoolean(R.bool.workmanager_test_configuration)) {
            c6862pW1 = new C6862pW1(applicationContext, null);
            c6862pW1.j = true;
        } else {
            if (!(!AbstractC8011tn2.o("androidx.work.workdb"))) {
                throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
            }
            C6862pW1 c6862pW2 = new C6862pW1(applicationContext, "androidx.work.workdb");
            c6862pW2.i = new C8019tp2(applicationContext, 15);
            c6862pW1 = c6862pW2;
        }
        c6862pW1.g = c6595oW2.a;
        C3591dI c3591dI = new C3591dI(qq.c);
        ArrayList arrayList = c6862pW1.d;
        arrayList.add(c3591dI);
        c6862pW1.a(C8247ug1.h);
        c6862pW1.a(new UT1(applicationContext, 2, 3));
        c6862pW1.a(C8247ug1.i);
        c6862pW1.a(C8247ug1.j);
        c6862pW1.a(new UT1(applicationContext, 5, 6));
        c6862pW1.a(C8247ug1.k);
        c6862pW1.a(C8247ug1.l);
        c6862pW1.a(C8247ug1.m);
        c6862pW1.a(new UT1(applicationContext));
        c6862pW1.a(new UT1(applicationContext, 10, 11));
        c6862pW1.a(C8247ug1.d);
        c6862pW1.a(C8247ug1.e);
        c6862pW1.a(C8247ug1.f);
        c6862pW1.a(C8247ug1.g);
        c6862pW1.l = false;
        c6862pW1.m = true;
        Executor executor = c6862pW1.g;
        if (executor == null && c6862pW1.h == null) {
            ExecutorC6112mi executorC6112mi = C6380ni.d;
            c6862pW1.h = executorC6112mi;
            c6862pW1.g = executorC6112mi;
        } else if (executor != null && c6862pW1.h == null) {
            c6862pW1.h = executor;
        } else if (executor == null) {
            c6862pW1.g = c6862pW1.h;
        }
        HashSet hashSet = c6862pW1.q;
        LinkedHashSet linkedHashSet = c6862pW1.p;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (!(!linkedHashSet.contains(Integer.valueOf(iIntValue)))) {
                    throw new IllegalArgumentException(AbstractC6494o8.j("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ", iIntValue).toString());
                }
            }
        }
        InterfaceC1724Qo2 c8770wd3 = c6862pW1.i;
        if (c8770wd3 == null) {
            c8770wd3 = new C8770wd3(28);
        }
        InterfaceC1724Qo2 interfaceC1724Qo2 = c8770wd3;
        if (c6862pW1.n > 0) {
            if (c6862pW1.c != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.".toString());
        }
        boolean z = c6862pW1.j;
        int i2 = c6862pW1.k;
        if (i2 == 0) {
            throw null;
        }
        Context context2 = c6862pW1.a;
        int i3 = i2 != 1 ? i2 : !((ActivityManager) context2.getSystemService("activity")).isLowRamDevice() ? 3 : 2;
        Executor executor2 = c6862pW1.g;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Executor executor3 = c6862pW1.h;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        QW qw = new QW(context2, c6862pW1.c, interfaceC1724Qo2, c6862pW1.o, arrayList, z, i3, executor2, executor3, c6862pW1.l, c6862pW1.m, linkedHashSet, c6862pW1.e, c6862pW1.f);
        Class cls = c6862pW1.b;
        String name = cls.getPackage().getName();
        String canonicalName = cls.getCanonicalName();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strConcat = canonicalName.replace('.', '_').concat("_Impl");
        try {
            WorkDatabase workDatabase = (WorkDatabase) Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, cls.getClassLoader()).newInstance();
            workDatabase.c = workDatabase.e(qw);
            Set setI = workDatabase.i();
            BitSet bitSet = new BitSet();
            Iterator it2 = setI.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                LinkedHashMap linkedHashMap = workDatabase.g;
                List list = qw.m;
                if (zHasNext) {
                    Class cls2 = (Class) it2.next();
                    int size = list.size() - 1;
                    if (size < 0) {
                        size = -1;
                        break;
                    }
                    while (true) {
                        int i4 = size - 1;
                        if (cls2.isAssignableFrom(list.get(size).getClass())) {
                            bitSet.set(size);
                            break;
                        }
                        if (i4 < 0) {
                            size = -1;
                            break;
                        }
                        size = i4;
                    }
                    if (size < 0) {
                        throw new IllegalArgumentException(("A required auto migration spec (" + cls2.getCanonicalName() + ") is missing in the database configuration.").toString());
                    }
                    linkedHashMap.put(cls2, list.get(size));
                } else {
                    int size2 = list.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i5 = size2 - 1;
                            if (!bitSet.get(size2)) {
                                throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
                            }
                            if (i5 < 0) {
                                break;
                            }
                            size2 = i5;
                        }
                    }
                    for (AbstractC7979tg1 abstractC7979tg1 : workDatabase.g()) {
                        int i6 = abstractC7979tg1.a;
                        C5050ik c5050ik = qw.d;
                        LinkedHashMap linkedHashMap2 = c5050ik.a;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i6))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i6));
                            if (map == null) {
                                map = R50.O;
                            }
                            zContainsKey = map.containsKey(Integer.valueOf(abstractC7979tg1.b));
                        } else {
                            zContainsKey = false;
                        }
                        if (!zContainsKey) {
                            c5050ik.a(abstractC7979tg1);
                        }
                    }
                    workDatabase.h().setWriteAheadLoggingEnabled(qw.g == 3);
                    workDatabase.f = qw.e;
                    workDatabase.b = qw.h;
                    new ArrayDeque();
                    workDatabase.e = qw.f;
                    Map mapJ = workDatabase.j();
                    BitSet bitSet2 = new BitSet();
                    Iterator it3 = mapJ.entrySet().iterator();
                    while (true) {
                        boolean zHasNext2 = it3.hasNext();
                        List list2 = qw.l;
                        if (!zHasNext2) {
                            int size3 = list2.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i7 = size3 - 1;
                                    if (!bitSet2.get(size3)) {
                                        throw new IllegalArgumentException("Unexpected type converter " + list2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                    }
                                    if (i7 >= 0) {
                                        size3 = i7;
                                    }
                                }
                            }
                            TD2 td2 = new TD2(context.getApplicationContext(), c6595oW2);
                            C8693wL1 c8693wL1 = new C8693wL1(context.getApplicationContext(), qq, c6595oW2, workDatabase);
                            return new C5791lW2(context.getApplicationContext(), qq, c6595oW2, workDatabase, (List) C6059mW2.W.g(context, qq, c6595oW2, workDatabase, td2, c8693wL1), c8693wL1, td2);
                        }
                        Map.Entry entry = (Map.Entry) it3.next();
                        Class cls3 = (Class) entry.getKey();
                        for (Class cls4 : (List) entry.getValue()) {
                            int size4 = list2.size() - 1;
                            if (size4 < 0) {
                                i = -1;
                                break;
                            }
                            while (true) {
                                int i8 = size4 - 1;
                                if (cls4.isAssignableFrom(list2.get(size4).getClass())) {
                                    bitSet2.set(size4);
                                    i = size4;
                                    break;
                                }
                                if (i8 < 0) {
                                    i = -1;
                                    break;
                                }
                                size4 = i8;
                            }
                            if (!(i >= 0)) {
                                throw new IllegalArgumentException(("A required type converter (" + cls4 + ") for " + cls3.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                            workDatabase.j.put(cls4, list2.get(i));
                        }
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strConcat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + cls + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls + ".canonicalName");
        }
    }

    public static final int c(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    public static final void d(PU pu, Throwable th) {
        try {
            RU ru = (RU) pu.N(C0675Gm0.S);
            if (ru != null) {
                ru.Q(pu, th);
            } else {
                AbstractC5255jW2.h(pu, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC4887i73.a(runtimeException, th);
                th = runtimeException;
            }
            AbstractC5255jW2.h(pu, th);
        }
    }
}
