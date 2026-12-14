package defpackage;

import java.nio.ByteBuffer;
import java.util.HashMap;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: loaded from: classes.dex */
public final class J30 {
    public final Interpreter a;
    public final Interpreter b;
    public final Object[] c;
    public final Object[] d;
    public final HashMap e;
    public final HashMap f;
    public final ByteBuffer g;
    public final ByteBuffer h;
    public final ByteBuffer i;
    public final ByteBuffer j;
    public final ByteBuffer k;
    public final ByteBuffer l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public final ByteBuffer o;
    public final ByteBuffer p;

    public J30(Interpreter interpreter, Interpreter interpreter2) {
        this.a = interpreter;
        this.b = interpreter2;
        HashMap map = new HashMap();
        this.e = map;
        HashMap map2 = new HashMap();
        this.f = map2;
        I30 i30D = H30.d(interpreter, 257);
        I30 i30D2 = H30.d(interpreter2, 512);
        ByteBuffer byteBufferA = H30.a(257);
        this.g = byteBufferA;
        ByteBuffer byteBufferA2 = H30.a(257);
        this.h = byteBufferA2;
        int i = i30D.c;
        ByteBuffer byteBufferA3 = H30.a(interpreter.getInputTensor(i).numElements());
        this.i = byteBufferA3;
        ByteBuffer byteBufferA4 = H30.a(interpreter.getInputTensor(i).numElements());
        this.j = byteBufferA4;
        ByteBuffer byteBufferA5 = H30.a(257);
        this.k = byteBufferA5;
        ByteBuffer byteBufferA6 = H30.a(512);
        this.l = byteBufferA6;
        ByteBuffer byteBufferA7 = H30.a(512);
        this.m = byteBufferA7;
        int i2 = i30D2.c;
        ByteBuffer byteBufferA8 = H30.a(interpreter2.getInputTensor(i2).numElements());
        this.n = byteBufferA8;
        ByteBuffer byteBufferA9 = H30.a(interpreter2.getInputTensor(i2).numElements());
        this.o = byteBufferA9;
        ByteBuffer byteBufferA10 = H30.a(512);
        this.p = byteBufferA10;
        Object[] objArr = new Object[3];
        objArr[i30D.a] = byteBufferA;
        objArr[i30D.b] = byteBufferA2;
        objArr[i] = byteBufferA3;
        AbstractC0450Ei.J(objArr);
        this.c = objArr;
        Object[] objArr2 = new Object[3];
        objArr2[i30D2.a] = byteBufferA6;
        objArr2[i30D2.b] = byteBufferA7;
        objArr2[i2] = byteBufferA8;
        AbstractC0450Ei.J(objArr2);
        this.d = objArr2;
        map.put(Integer.valueOf(H30.c(interpreter, 257)), byteBufferA5);
        map.put(Integer.valueOf(H30.f(interpreter)), byteBufferA4);
        map2.put(Integer.valueOf(H30.c(interpreter2, 512)), byteBufferA10);
        map2.put(Integer.valueOf(H30.f(interpreter2)), byteBufferA9);
    }

    public final void a(float[] fArr, float[] fArr2, float[] fArr3) {
        H30.e(this.l, fArr);
        H30.e(this.m, fArr2);
        ByteBuffer byteBuffer = this.n;
        byteBuffer.rewind();
        ByteBuffer byteBuffer2 = this.p;
        byteBuffer2.rewind();
        ByteBuffer byteBuffer3 = this.o;
        byteBuffer3.rewind();
        this.b.runForMultipleInputsOutputs(this.d, this.f);
        byteBuffer2.rewind();
        byteBuffer2.asFloatBuffer().get(fArr3);
        byteBuffer3.rewind();
        byteBuffer.rewind();
        byteBuffer.put(byteBuffer3);
        byteBuffer.rewind();
        byteBuffer3.rewind();
    }

    public final void b(float[] fArr, float[] fArr2, float[] fArr3) {
        H30.e(this.g, fArr);
        H30.e(this.h, fArr2);
        ByteBuffer byteBuffer = this.i;
        byteBuffer.rewind();
        ByteBuffer byteBuffer2 = this.k;
        byteBuffer2.rewind();
        ByteBuffer byteBuffer3 = this.j;
        byteBuffer3.rewind();
        this.a.runForMultipleInputsOutputs(this.c, this.e);
        byteBuffer2.rewind();
        byteBuffer2.asFloatBuffer().get(fArr3);
        byteBuffer3.rewind();
        byteBuffer.rewind();
        byteBuffer.put(byteBuffer3);
        byteBuffer.rewind();
        byteBuffer3.rewind();
    }
}
