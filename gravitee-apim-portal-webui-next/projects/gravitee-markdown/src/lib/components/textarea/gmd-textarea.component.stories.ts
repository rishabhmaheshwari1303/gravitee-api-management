/*
 * Copyright (C) 2026 The Gravitee team (http://gravitee.io)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
import { importProvidersFrom } from '@angular/core';
import { Meta, moduleMetadata, StoryObj, applicationConfig } from '@storybook/angular';

import { GmdTextareaComponent } from './gmd-textarea.component';
import { GraviteeMarkdownEditorModule } from '../../gravitee-markdown-editor/gravitee-markdown-editor.module';
import { GraviteeMarkdownViewerModule } from '../../gravitee-markdown-viewer/gravitee-markdown-viewer.module';

export default {
  title: 'Gravitee Markdown/Components/Textarea',
  component: GmdTextareaComponent,
  parameters: {
    layout: 'centered',
  },
  decorators: [
    moduleMetadata({
      imports: [GmdTextareaComponent, GraviteeMarkdownViewerModule],
    }),
    applicationConfig({
      providers: [importProvidersFrom(GraviteeMarkdownEditorModule.forRoot({ theme: 'vs', baseUrl: '.' }))],
    }),
  ],
} as Meta<GmdTextareaComponent>;

export const Basic: StoryObj<GmdTextareaComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px;">
        <gmd-textarea name="basic" label="Basic Textarea" placeholder="Enter your message..."></gmd-textarea>
      </div>
    `,
  }),
};

export const Required: StoryObj<GmdTextareaComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px;">
        <gmd-textarea name="required" label="Required Textarea" required="true" placeholder="This field is required"></gmd-textarea>
      </div>
    `,
  }),
};

export const CustomRows: StoryObj<GmdTextareaComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px; display: flex; flex-direction: column; gap: 16px;">
        <gmd-textarea name="small" label="Small (2 rows)" rows="2" placeholder="2 rows"></gmd-textarea>
        <gmd-textarea name="default" label="Default (4 rows)" rows="4" placeholder="4 rows (default)"></gmd-textarea>
        <gmd-textarea name="large" label="Large (8 rows)" rows="8" placeholder="8 rows"></gmd-textarea>
      </div>
    `,
  }),
};

export const WithValidation: StoryObj<GmdTextareaComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px; display: flex; flex-direction: column; gap: 16px;">
        <gmd-textarea 
          name="minmax" 
          label="Min/Max Length" 
          minLength="10" 
          maxLength="200" 
          placeholder="10-200 characters">
        </gmd-textarea>
        <gmd-textarea 
          name="pattern" 
          label="Pattern Validation" 
          pattern="[A-Za-z0-9\\s]+" 
          placeholder="Alphanumeric only">
        </gmd-textarea>
        <gmd-textarea 
          name="required" 
          label="Required with Validation" 
          required="true" 
          minLength="20" 
          maxLength="500" 
          placeholder="Required, 20-500 characters">
        </gmd-textarea>
      </div>
    `,
  }),
};

export const WithFieldKey: StoryObj<GmdTextareaComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px; display: flex; flex-direction: column; gap: 16px;">
        <gmd-textarea 
          name="description" 
          label="Description" 
          fieldKey="description" 
          required="true" 
          minLength="10" 
          maxLength="500" 
          placeholder="Describe your use case...">
        </gmd-textarea>
        <gmd-textarea 
          name="notes" 
          label="Additional Notes" 
          fieldKey="notes" 
          rows="6" 
          placeholder="Any additional information...">
        </gmd-textarea>
      </div>
    `,
  }),
  parameters: {
    docs: {
      description: {
        story: 'Textarea fields configured with field keys. These fields emit validation events for form state aggregation.',
      },
    },
  },
};

export const InMarkdownViewer: StoryObj = {
  render: () => ({
    template: `
      <div style="width: 600px;">
        <gmd-viewer [content]="content"></gmd-viewer>
      </div>
    `,
    props: {
      content: `# Textarea Examples

<gmd-textarea name="message" label="Message" required="true" minLength="10" maxLength="500"></gmd-textarea>

<gmd-textarea name="description" label="Description" rows="6" placeholder="Enter a detailed description..."></gmd-textarea>

<gmd-textarea name="comments" label="Comments" rows="3" placeholder="Any additional comments..."></gmd-textarea>
`,
    },
  }),
  parameters: {
    docs: {
      description: {
        story: 'Textarea components rendered within the GMD viewer, showing how they appear in actual markdown content.',
      },
    },
  },
};
