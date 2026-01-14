# Textarea Component

Multi-line text input with label, validation, and error display. It is designed for GMD forms and can emit field state when `fieldKey` is provided.

## Usage

### Basic

```html
<gmd-textarea name="message" label="Message" placeholder="Type your message..."></gmd-textarea>
```

### Required with validation

```html
<gmd-textarea name="description" label="Description" required="true" minLength="10" maxLength="500"></gmd-textarea>
```

### Field key for form state

```html
<gmd-textarea name="notes" label="Notes" fieldKey="notes"></gmd-textarea>
```

## Properties

| Property | Type | Default | Description |
| --- | --- | --- | --- |
| `fieldKey` | `string \| undefined` | `undefined` | Key used to emit form state events. |
| `name` | `string` | `''` | Textarea name and id. |
| `label` | `string \| undefined` | `undefined` | Label shown above the textarea. |
| `placeholder` | `string \| undefined` | `undefined` | Placeholder text. |
| `value` | `string \| undefined` | `undefined` | Initial value. |
| `required` | `boolean` | `false` | Marks the field as required. |
| `minLength` | `number \| string \| undefined` | `undefined` | Minimum length constraint. |
| `maxLength` | `number \| string \| undefined` | `undefined` | Maximum length constraint. |
| `pattern` | `string \| undefined` | `undefined` | RegExp pattern constraint. |
| `rows` | `number` | `4` | Visible number of rows. |
| `readonly` | `boolean` | `false` | Marks the field as read-only. |
| `disabled` | `boolean` | `false` | Disables the field. |

## Theming tokens

| Token | CSS Variable | Default |
| --- | --- | --- |
| `label-text-size` | `--gmd-textarea-label-text-size` | `0.875rem` |
| `label-text-weight` | `--gmd-textarea-label-text-weight` | `500` |
| `label-text-color` | `--gmd-textarea-label-text-color` | `inherit` |
| `required-text-color` | `--gmd-textarea-required-text-color` | `var(--gmd-error, #d32f2f)` |
| `field-text-size` | `--gmd-textarea-field-text-size` | `1rem` |
| `field-text-color` | `--gmd-textarea-field-text-color` | `inherit` |
| `field-border-width` | `--gmd-textarea-field-border-width` | `1px` |
| `field-border-color` | `--gmd-textarea-field-border-color` | `var(--gmd-border, <theme outline>)` |
| `field-border-radius` | `--gmd-textarea-field-border-radius` | `<theme container-shape>` |
| `field-background-color` | `--gmd-textarea-field-background-color` | `#ffffff` |
| `field-focus-border-color` | `--gmd-textarea-field-focus-border-color` | `var(--gmd-primary, <theme primary>)` |
| `field-disabled-background-color` | `--gmd-textarea-field-disabled-background-color` | `var(--gmd-disabled-bg, #f5f5f5)` |
| `error-text-color` | `--gmd-textarea-error-text-color` | `var(--gmd-error, #d32f2f)` |
| `error-text-size` | `--gmd-textarea-error-text-size` | `0.8125rem` |

### SCSS override example

```scss
@use '@gravitee/gravitee-markdown' as gmd;

.my-scope {
  @include gmd.textarea-overrides((
    field-border-color: #94a3b8,
    field-focus-border-color: #2563eb,
    error-text-color: #dc2626,
  ));
}
```
