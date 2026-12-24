package org.lucee.extension.log4j.appender;

import org.apache.logging.log4j.core.Appender;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.appender.AbstractAppender;
import org.apache.logging.log4j.core.config.Property;
import org.apache.logging.log4j.core.filter.Filterable;

/**
 * Adds an appender to a logger under another name. It only forwards the events, the target is started and stopped by its owner.
 */
public final class RenamedAppender extends AbstractAppender {

	private final Appender target;

	public RenamedAppender(Appender target, String name) {
		super(name, target instanceof Filterable ? ((Filterable) target).getFilter() : null, target.getLayout(), target.ignoreExceptions(), Property.EMPTY_ARRAY);
		this.target = target;
		start();
	}

	@Override
	public void append(LogEvent event) {
		target.append(event);
	}
}
