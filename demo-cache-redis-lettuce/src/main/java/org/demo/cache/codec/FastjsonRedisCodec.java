package org.demo.cache.codec;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import io.lettuce.core.codec.RedisCodec;
import io.netty.buffer.Unpooled;

import java.nio.ByteBuffer;

public class FastjsonRedisCodec implements RedisCodec<String, Object> {
    @Override
    public String decodeKey(ByteBuffer bytes) {
        return new String(bytes.array());
    }

    @Override
    public Object decodeValue(ByteBuffer bytes) {
        byte[] buff = new byte[bytes.remaining()];
        bytes.get(buff);
        return JSON.parse(buff);
    }

    @Override
    public ByteBuffer encodeKey(String key) {
        return ByteBuffer.wrap(key.getBytes());
    }

    @Override
    public ByteBuffer encodeValue(Object value) {
        return ByteBuffer.wrap(JSON.toJSONBytes(value, SerializerFeature.WriteClassName, SerializerFeature.WriteBigDecimalAsPlain));
    }
}
